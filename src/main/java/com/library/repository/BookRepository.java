package main.java.com.library.repository;

import main.java.com.library.model.Book;
import java.util.*;

public class BookRepository {
    private Map<String, Book> books = new HashMap<>();

    public void add(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void remove(String isbn) {
        books.remove(isbn);
    }

    public Book get(String isbn) {
        return books.get(isbn);
    }

    public Collection<Book> getAll() {
        return books.values();
    }
}
