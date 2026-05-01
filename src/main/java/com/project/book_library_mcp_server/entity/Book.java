package com.project.book_library_mcp_server.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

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



    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public Book(){}



    public Long getId() {
        return id;
    }

    public Book(String bookName,  String author, int publicationYear, String genre,BigDecimal price) {

        this.bookName = bookName;

        this.author = author;
        this.publicationYear = publicationYear;
        this.genre = genre;

        this.price = price;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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


}
