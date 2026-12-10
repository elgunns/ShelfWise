package shelfwise.service;

import shelfwise.model.Book;
import shelfwise.model.Genre;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// The books the library has when the program starts without a save file.
public class DefaultCatalog {

    public static List<Book> createBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("978-0134685991", "Effective Java", "Joshua Bloch",
                Genre.PROGRAMMING, new BigDecimal("45.00")));
        books.add(new Book("978-0132350884", "Clean Code", "Robert C. Martin",
                Genre.PROGRAMMING, new BigDecimal("38.00")));
        books.add(new Book("978-0596009205", "Head First Java", "Kathy Sierra",
                Genre.PROGRAMMING, new BigDecimal("35.00")));
        books.add(new Book("978-0262033848", "Introduction to Algorithms", "Thomas H. Cormen",
                Genre.PROGRAMMING, new BigDecimal("70.00")));
        books.add(new Book("978-1285740621", "Calculus", "James Stewart",
                Genre.MATHEMATICS, new BigDecimal("60.00")));
        books.add(new Book("978-0553380163", "A Brief History of Time", "Stephen Hawking",
                Genre.SCIENCE, new BigDecimal("18.00")));
        books.add(new Book("978-0062316097", "Sapiens", "Yuval Noah Harari",
                Genre.HISTORY, new BigDecimal("22.00")));
        books.add(new Book("978-0451524935", "1984", "George Orwell",
                Genre.FICTION, new BigDecimal("12.00")));
        return books;
    }
}
