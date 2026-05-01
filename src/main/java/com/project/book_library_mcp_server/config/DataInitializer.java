package com.project.book_library_mcp_server.config;


import com.project.book_library_mcp_server.service.BookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    private final BookService bookService;

    public DataInitializer(BookService bookService) {
        this.bookService = bookService;
    }


    @Override
    public void run(String... args) {
        if (bookService.getTotalBooksCount() == 0) {
            initializeSampleBooks();
        }
    }

    private void initializeSampleBooks() {
        try {
            // Classic Literature
            bookService.addBook(
                    "To Kill a Mockingbird",
                    "Harper Lee",
                    1960,
                    "Classic Literature",
                    new BigDecimal("12.99")
            );

            bookService.addBook(
                    "1984",
                    "George Orwell",
                    1949,
                    "Classic Literature",
                    new BigDecimal("13.99")
            );

            bookService.addBook(
                    "Pride and Prejudice",
                    "Jane Austen",
                    1813,
                    "Classic Literature",
                    new BigDecimal("10.99")
            );

            bookService.addBook(
                    "The Great Gatsby",
                    "F. Scott Fitzgerald",
                    1925,
                    "Classic Literature",
                    new BigDecimal("11.99")
            );
            bookService.addBook(
                    "Dune",
                    "Frank Herbert",
                    1965,
                    "Science Fiction",
                    new BigDecimal("16.99")
            );

            bookService.addBook(
                    "The Hitchhiker's Guide to the Galaxy",
                    "Douglas Adams",
                    1979,
                    "Science Fiction",
                    new BigDecimal("12.99")
            );

            bookService.addBook(
                    "Sapiens",
                    "Yuval Noah Harari",
                    2011,
                    "Non Fiction",
                    new BigDecimal("19.99")
            );


        } catch (Exception e) {
            System.err.println("Error initializing sample books: " + e.getMessage());
        }
    }
}
