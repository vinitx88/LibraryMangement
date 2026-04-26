package main.java.com.library.strategy;

import main.java.com.library.model.Book;
import java.util.ArrayList;
import java.util.List;

public class IsbnSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String query) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getIsbn() != null &&
                    book.getIsbn().equalsIgnoreCase(query)) {
                result.add(book);
            }
        }

        return result;
    }
}
