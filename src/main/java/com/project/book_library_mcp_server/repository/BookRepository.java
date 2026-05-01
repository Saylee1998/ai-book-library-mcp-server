package com.project.book_library_mcp_server.repository;

import com.project.book_library_mcp_server.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByBookNameIgnoreCase(String bookName);

    List<Book> findByBookNameContainingIgnoreCase(String bookName);

    List<Book> findByAuthorContainingIgnoreCase(String author);

    List<Book> findByGenreIgnoreCase(String genre);

    List<Book> findByPublicationYear(Integer publicationYear);

   // Optional<Book> findByIsbn(String isbn);

    List<Book> findByPriceLessThanEqual(BigDecimal price);

    List<Book> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);




}
