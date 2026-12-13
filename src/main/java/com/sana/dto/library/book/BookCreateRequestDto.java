package com.sana.dto.library.book;

import jakarta.validation.constraints.NotNull;

public class BookCreateRequestDto {

    @NotNull
    private final String title;

    @NotNull
    private final String author;

    @NotNull
    private final String isbn;

    @NotNull
    private final int publicationYear;

    public BookCreateRequestDto(
            String title,
            String author,
            String isbn,
            int publicationYear) {

        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }
}