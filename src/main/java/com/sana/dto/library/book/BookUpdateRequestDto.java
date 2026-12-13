package com.sana.dto.library.book;

import jakarta.validation.constraints.NotNull;

public class BookUpdateRequestDto {

    @NotNull
    private final Long id;

    @NotNull
    private final String title;

    @NotNull
    private final String author;

    @NotNull
    private final String isbn;

    @NotNull
    private final int publicationYear;

    public BookUpdateRequestDto(
            Long id,
            String title,
            String author,
            String isbn,
            int publicationYear) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
    }

    public Long getId() {
        return id;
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