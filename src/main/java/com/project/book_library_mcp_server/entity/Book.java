package com.project.book_library_mcp_server.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Book name is required")
    @Column(name = "book_name", nullable = false)
    private String bookName;




    @NotBlank
    @Column(nullable = false)
    private String author;

    @Min(1800)
    @Max(2100)
    @Column(nullable = false)
    private  int publicationYear;

    @NotBlank
    @Column(nullable = false)
    private String genre;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String isbn;

    public Book(){}



    public Long getId() {
        return id;
    }

    public Book(String bookName,  String author, int publicationYear, String genre, String isbn) {

        this.bookName = bookName;

        this.author = author;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.isbn = isbn;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }


    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
