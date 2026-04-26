package main.java.com.library.service;

import main.java.com.library.model.*;
import main.java.com.library.repository.*;

public class LendingService {

    private BookRepository bookRepo;
    private PatronRepository patronRepo;

    public LendingService(BookRepository b, PatronRepository p) {
        this.bookRepo = b;
        this.patronRepo = p;
    }

    public void checkout(String isbn, String patronId) {
        Book book = bookRepo.get(isbn);
        Patron patron = patronRepo.get(patronId);

        if (book == null || patron == null) return;

        if (!book.isAvailable()) {
            System.out.println("Book not available");
            return;
        }

        book.setAvailable(false);
        Loan loan = new Loan(book);
        patron.addLoan(loan);
    }

    public void returnBook(String isbn, String patronId) {
        Book book = bookRepo.get(isbn);
        Patron patron = patronRepo.get(patronId);

        book.setAvailable(true);
    }
}
