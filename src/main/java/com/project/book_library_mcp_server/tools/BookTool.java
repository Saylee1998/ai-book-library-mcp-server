package com.project.book_library_mcp_server.tools;

import com.project.book_library_mcp_server.entity.Book;
import com.project.book_library_mcp_server.service.BookService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookTool {
    private final BookService bookService;

    public BookTool(BookService bookService) {
        this.bookService = bookService;
    }

    @Tool(name = "add_Book", description = "Add a new book to the library")
    public Book addBook(String bookName, String author, int publicationYear,
                        String genre, String isbn){

        return bookService.addBook(bookName,author,publicationYear,genre,isbn);
    }

    @Tool(name = "get_all_Book", description = "Get all books from the library")
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    @Tool(name = "get_book_by_id", description = "Get a book by its id")
    public Book getBookById(Long id){
        return bookService.getBookById(id);
    }

    @Tool(name = "search_books_by_name", description = "Search books by book name")
    public List<Book> searchBooksByName(String bookName){
        return bookService.searchBooksByName(bookName);
    }

    @Tool(name = "search_books_by_author_name", description = "Search books by author name")
    public List<Book> searchBooksByAuthor(String author){
        return bookService.searchBooksByAuthor(author);
    }

    @Tool(name = "get_books_by_genre", description = "Get books by genre")
    public List<Book> getBooksByGenre(String genre){
        return bookService.getBooksByGenre(genre);
    }

    @Tool(name = "get_books_by_year", description = "Get books by publication year")
    public List<Book> getBooksByYear(int year){
        return bookService.getBooksByYear(year);
    }

    @Tool(name = "delete_book", description = "Delete a book by id")
    public String deleteBook(Long id){
        return bookService.deleteBook(id);
    }


}
