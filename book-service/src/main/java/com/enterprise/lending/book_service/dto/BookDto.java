package com.enterprise.lending.book_service.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class BookDto {

    @NotBlank(message = "Error: Not Blank!")
    private String title;

    @NotBlank(message = "Error: Author Name Not Blank!")
    private String author;

    @NotBlank(message = "Error: ISBN Not Blank!")
    @Pattern(regexp = "^[0-9]{10,13}$", message = "Error: Should be 10-13 digits")
    private String isbn;

    @Min(value = 0, message = "Error: Must be Greater than zero!")
    private int availableCopies;

    public BookDto() {
    }

    public BookDto(String title, String author, String isbn, int availableCopies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.availableCopies = availableCopies;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
}
