package com.example.library.model;

import jakarta.validation.constraints.*;
import java.util.Objects;

public class Book {
    private Long id;

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 2, max = 200, message = "Title length must be between 2 and 200")
    private String title;

    @NotBlank(message = "Author cannot be blank")
    private String author;

    @Min(value = 1400, message = "Year must be >= 1400")
    @Max(value = 2100, message = "Year must be <= 2100")
    private int year;

    public Book() {}

    public Book(Long id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return year == book.year && Objects.equals(id, book.id) && Objects.equals(title, book.title) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, year);
    }
}
