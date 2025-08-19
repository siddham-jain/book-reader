package utils;

import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import model.Book;

public class DatasetReaderImpl implements DatasetReader{


    @Override
    public List<Book> readBooksFromDataset(String data) {
        List<Book> books = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            return books;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(data))) {
            String line;
            boolean isFirst = true;
            while ((line = reader.readLine()) != null) {
                if (isFirst) { // skip header
                    isFirst = false;
                    continue;
                }
                String[] parts = splitCsvLine(line);
                if (parts.length < 7) {
                    continue;
                }
                String title = parts[0];
                String author = parts[1];
                float userRating = parseFloatOrDefault(parts[2], -1f);
                int reviews = parseIntOrDefault(parts[3], 0);
                int price = parseIntOrDefault(parts[4], 0);
                int year = parseIntOrDefault(parts[5], 0);
                String genre = parts[6];
                books.add(new Book(title, author, userRating, reviews, price, year, genre));
            }
        } catch (IOException e) {
            // ignore and return whatever parsed so far
        }
        return books;
    }

    private static String[] splitCsvLine(String line) {
        List<String> columns = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                columns.add(current.toString().trim());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        columns.add(current.toString().trim());
        return columns.toArray(new String[0]);
    }

    private static int parseIntOrDefault(String s, int defaultValue) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception ignored) {
            return defaultValue;
        }
    }

    private static float parseFloatOrDefault(String s, float defaultValue) {
        try {
            return Float.parseFloat(s.trim());
        } catch (Exception ignored) {
            return defaultValue;
        }
    }
}
