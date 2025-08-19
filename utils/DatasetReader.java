package utils;

import java.util.*;

import model.*;

public interface DatasetReader {
    List<Book> readBooksFromDataset(String dataset);
}
