package com.project.book_library_mcp_server.config;

import com.project.book_library_mcp_server.entity.Book;
import com.project.book_library_mcp_server.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final BookRepository bookRepository;

    public DataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() == 0) {
            bookRepository.save(new Book(
                    "Clean Code",
                    "Robert C. Martin",
                    2008,
                    "Programming",
                    "9780132350884"
            ));

            bookRepository.save(new Book(
                    "Effective Java",
                    "Joshua Bloch",
                    2018,
                    "Programming",
                    "9780134685991"
            ));

            bookRepository.save(new Book(
                    "The Pragmatic Programmer",
                    "Andrew Hunt and David Thomas",
                    1999,
                    "Programming",
                    "9780201616224"
            ));
        }
    }
}
