package main.java.com.library;

import main.java.com.library.model.*;
import main.java.com.library.repository.*;
import main.java.com.library.service.*;

public class Main {
    public static void main(String[] args) {

        BookRepository bookRepo = new BookRepository();
        PatronRepository patronRepo = new PatronRepository();

        LendingService lendingService = new LendingService(bookRepo, patronRepo);

        Book book = new Book("Atomic Habits", "James Clear", "123", 2018);
        Patron patron = new Patron("1", "Vinit");

        bookRepo.add(book);
        patronRepo.add(patron);

        lendingService.checkout("123", "1");
        lendingService.returnBook("123", "1");
    }
}