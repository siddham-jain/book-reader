package service;

import java.util.*;
import model.Book;

public class BookServiceImpl implements BookService{
    private final List<Book> allBooks;
    private final Map<String, List<Book>> authorToBooks;
    private final Map<String, Integer> authorToCount;
    private final Map<Float, List<Book>> ratingToBooks;

    public BookServiceImpl(List<Book> books) {
        this.allBooks = books == null ? new ArrayList<>() : new ArrayList<>(books);
        this.authorToBooks = new HashMap<>();
        this.authorToCount = new HashMap<>();
        this.ratingToBooks = new HashMap<>();
        buildIndexes();
    }

    private void buildIndexes() {
        for (Book b : allBooks) {
            String author = b.getAuthor();
        
            // add book to authorToBooks map
            List<Book> booksByAuthor = authorToBooks.get(author);
            if (booksByAuthor == null) {
                booksByAuthor = new ArrayList<>();
                authorToBooks.put(author, booksByAuthor);
            }
            booksByAuthor.add(b);
        
            Integer count = authorToCount.get(author);
            if (count == null) {
                authorToCount.put(author, 1);
            } else {
                authorToCount.put(author, count + 1);
            }
        
            // add books to ratingToBooks map
            float rating = b.getUserRating();
            List<Book> booksByRating = ratingToBooks.get(rating);
            if (booksByRating == null) {
                booksByRating = new ArrayList<>();
                ratingToBooks.put(rating, booksByRating);
            }
            booksByRating.add(b);
        }        
    }

    @Override
    public int countBooksByAuthor(String author) {
        if (author == null) return 0;
        return authorToCount.getOrDefault(author, 0);
    }

    @Override
    public Set<String> getAllAuthors() {
        return new HashSet<>(authorToBooks.keySet());
    }

    @Override
    public List<String> getBookTitlesByAuthor(String author) {
        List<Book> list = authorToBooks.get(author);
        if (list == null) return Collections.emptyList();
        List<String> titles = new ArrayList<>(list.size());
        for (Book b : list) titles.add(b.getTitle());
        return titles;
    }

    @Override
    public List<Book> getBooksByUserRating(float rating) {
        List<Book> list = ratingToBooks.get(rating);
        if (list == null) return Collections.emptyList();
        return new ArrayList<>(list);
    }

    @Override
    public List<Map.Entry<String, Integer>> getBookTitlesAndPricesByAuthor(String author) {
        List<Book> list = authorToBooks.get(author);
        if (list == null) return Collections.emptyList();
        List<Map.Entry<String, Integer>> result = new ArrayList<>(list.size());
        for (Book b : list) {
            result.add(new AbstractMap.SimpleEntry<>(b.getTitle(), b.getPrice()));
        }
        return result;
    }
}
