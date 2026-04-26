package main.java.com.library.model;

import java.time.LocalDate;

public class Loan {
    private Book book;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public Loan(Book book) {
        this.book = book;
        this.borrowDate = LocalDate.now();
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
    }

    public Book getBook() { return book; }
}
