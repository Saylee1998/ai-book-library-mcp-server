package com.project.book_library_mcp_server.service;


import com.project.book_library_mcp_server.entity.Book;
import com.project.book_library_mcp_server.repository.BookRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BookService {

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    private final BookRepository bookRepository;

    public Book addBook(String bookName, String author, int publicationYear,
                        String genre, BigDecimal price){
        Book book = new Book(bookName, author, publicationYear, genre,price);
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBookById(Long id){
        return bookRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Book not found with id:" + id));
    }

    public List<Book> searchBooksByName(String bookName){
        return bookRepository.findByBookNameContainingIgnoreCase(bookName);
    }

   public List<Book> searchBooksByAuthor(String author){
        return bookRepository.findByAuthorContainingIgnoreCase(author);
   }

    public List<Book> getBooksByGenre(String genre){
        return bookRepository.findByGenreIgnoreCase(genre);
    }

    public List<Book> getBooksByYear(int year){
        return bookRepository.findByPublicationYear(year);
    }

    public String deleteBook(Long id){
        Book book = getBookById(id);
        bookRepository.delete(book);

        return "Deleted book: " + book.getBookName();
    }

    public Book updateBook(Long id, String bookName, String author, int publicationYear, String genre,  BigDecimal price) {
        Book existingBook = getBookById(id);

        existingBook.setBookName(bookName);
        existingBook.setAuthor(author);
        existingBook.setPublicationYear(publicationYear);
        existingBook.setGenre(genre);

        existingBook.setPrice(price);

        return bookRepository.save(existingBook);
    }

    public List<Book> getBooksByMaxPrice(BigDecimal maxPrice) {
        return bookRepository.findByPriceLessThanEqual(maxPrice);
    }

    public List<Book> getBooksByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return bookRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public long getTotalBooksCount() {
        return bookRepository.count();
    }

}
