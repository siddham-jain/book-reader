import java.util.*;

import model.Book;
import service.BookService;
import service.BookServiceImpl;
import utils.DatasetReader;
import utils.DatasetReaderImpl;

public class driver {
    public static void main(String[] args) {
        Set<String> knownCommands = new HashSet<>(Arrays.asList(
            "countByAuthor", "authors", "titlesByAuthor", "booksByRating", "pricesByAuthor"
        ));

        String datasetPath = "bestsellers_with_categories.csv";
        String command;
        int startIndex;

        if (args.length == 0) {
            printUsage();
            return;
        }

        if (knownCommands.contains(args[0])) {
            command = args[0];
            startIndex = 1;
        } else {
            datasetPath = args[0];
            if (args.length < 2) {
                printUsage();
                return;
            }
            command = args[1];
            startIndex = 2;
        }

        DatasetReader reader = new DatasetReaderImpl();
        List<Book> books = reader.readBooksFromDataset(datasetPath);

        if (books.isEmpty()) {
            System.out.println("No books loaded. Ensure the CSV exists at: " + datasetPath);
            printUsage();
            return;
        }

        BookService service = new BookServiceImpl(books);

        switch (command) {
            case "countByAuthor": {
                String author = joinFromIndex(args, startIndex);
                System.out.println(service.countBooksByAuthor(author));
                break;
            }
            case "authors": {
                for (String a : service.getAllAuthors()) {
                    System.out.println(a);
                }
                break;
            }
            case "titlesByAuthor": {
                String author = joinFromIndex(args, startIndex);
                for (String title : service.getBookTitlesByAuthor(author)) {
                    System.out.println(title);
                }
                break;
            }
            case "booksByRating": {
                try {
                    float rating = Float.parseFloat(args[startIndex]);
                    for (Book b : service.getBooksByUserRating(rating)) {
                        System.out.println(b.getTitle() + " | " + b.getAuthor() + " | " + b.getUserRating());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid rating. Provide a number like 4.7");
                }
                break;
            }
            case "pricesByAuthor": {
                String author = joinFromIndex(args, startIndex);
                for (Map.Entry<String, Integer> e : service.getBookTitlesAndPricesByAuthor(author)) {
                    System.out.println(e.getKey() + ": $" + e.getValue());
                }
                break;
            }
            default: {
                printUsage();
            }
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java driver <command> [args]\n" +
                "   or: java driver <csvPath> <command> [args]\n" +
                "Commands:\n" +
                "  countByAuthor \"Author Name\"\n" +
                "  authors\n" +
                "  titlesByAuthor \"Author Name\"\n" +
                "  booksByRating <rating>\n" +
                "  pricesByAuthor \"Author Name\"");
    }

    private static String joinFromIndex(String[] parts, int startIndex) {
        StringBuilder sb = new StringBuilder();
        for (int i = startIndex; i < parts.length; i++) {
            if (i > startIndex) sb.append(' ');
            sb.append(parts[i]);
        }
        return sb.toString();
    }
}
