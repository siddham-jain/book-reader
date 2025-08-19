package service;

import java.util.*;
import model.Book;

public interface BookService {
    int countBooksByAuthor(String author);

    Set<String> getAllAuthors();

    List<String> getBookTitlesByAuthor(String author);

    List<Book> getBooksByUserRating(float rating);

    List<Map.Entry<String, Integer>> getBookTitlesAndPricesByAuthor(String author);
}
