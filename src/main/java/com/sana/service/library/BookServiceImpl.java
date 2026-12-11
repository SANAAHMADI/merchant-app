
package com.sana.service.library;

import com.sana.dto.library.book.BookCreateRequestDto;
import com.sana.dto.library.book.BookResponseDto;
import com.sana.dto.library.book.BookUpdateRequestDto;
import com.sana.exception.library.BookNotFoundException;
import com.sana.exception.library.DuplicateIsbnException;
import com.sana.exception.library.InvalidBookException;
import com.sana.model.library.Book;
import com.sana.datasource.library.BookRepository;
import com.sana.util.LibraryIdGenerator;

import java.time.LocalDate;
import java.util.List;

public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final LibraryIdGenerator idGenerator;

    public BookServiceImpl(
            BookRepository bookRepository,
            LibraryIdGenerator idGenerator) {

        this.bookRepository = bookRepository;
        this.idGenerator = idGenerator;
    }

    @Override
    public BookResponseDto registerBook(BookCreateRequestDto request) {

        validateBook(request);

        String normalizedIsbn = normalizeIsbn(request.getIsbn());

        if (bookRepository.findByIsbn(normalizedIsbn).isPresent()) {
            throw new DuplicateIsbnException(normalizedIsbn);
        }

        Long id = idGenerator.nextId();

        Book book = new Book(
                id,
                request.getTitle().trim(),
                request.getAuthor().trim(),
                normalizedIsbn,
                request.getPublicationYear()
        );

        bookRepository.save(book);

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }

    private void validateBook(BookCreateRequestDto request) {

        if (request == null) {
            throw new InvalidBookException("Book request cannot be null.");
        }

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new InvalidBookException("Title cannot be empty.");
        }

        if (request.getTitle().trim().length() > 150) {
            throw new InvalidBookException("Title cannot exceed 150 characters.");
        }

        if (request.getAuthor() == null || request.getAuthor().isBlank()) {
            throw new InvalidBookException("Author cannot be empty.");
        }

        if (request.getAuthor().trim().length() > 100) {
            throw new InvalidBookException("Author cannot exceed 100 characters.");
        }

        String isbn = normalizeIsbn(request.getIsbn());

        if (!isValidIsbn(isbn)) {
            throw new InvalidBookException("Invalid ISBN format.");
        }

        int currentYear = LocalDate.now().getYear();

        if (request.getPublicationYear() <= 0 ||
                request.getPublicationYear() > currentYear) {
            throw new InvalidBookException(
                    "Publication year cannot be in the future."
            );
        }
    }

    private String normalizeIsbn(String isbn) {

        if (isbn == null) {
            return "";
        }

        return isbn.replace("-", "")
                .replace(" ", "")
                .toUpperCase();
    }

    private boolean isValidIsbn(String isbn) {
        return isbn != null && isbn.matches("\\d{10}");
    }

    @Override
    public List<BookResponseDto> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(book -> new BookResponseDto(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getIsbn(),
                        book.getPublicationYear()
                ))
                .toList();
    }

    @Override
    public void validateIsbnForRegistration(String isbn) {

        String normalizedIsbn = normalizeIsbn(isbn);

        if (!isValidIsbn(normalizedIsbn)) {
            throw new InvalidBookException("Invalid ISBN format.");
        }

        if (bookRepository.findByIsbn(normalizedIsbn).isPresent()) {
            throw new DuplicateIsbnException(normalizedIsbn);
        }
    }

    @Override
    public BookResponseDto getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with ID: " + id)
                );

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }

    private void validateBookUpdate(BookUpdateRequestDto request) {

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new InvalidBookException("Book title cannot be empty.");
        }

        if (request.getTitle().trim().length() > 150) {
            throw new InvalidBookException("Book title cannot exceed 150 characters.");
        }

        if (request.getAuthor() == null || request.getAuthor().isBlank()) {
            throw new InvalidBookException("Author name cannot be empty.");
        }

        if (request.getAuthor().trim().length() > 100) {
            throw new InvalidBookException("Author name cannot exceed 100 characters.");
        }

        if (request.getIsbn() == null || request.getIsbn().isBlank()) {
            throw new InvalidBookException("ISBN cannot be empty.");
        }

        String normalizedIsbn = normalizeIsbn(request.getIsbn());

        if (!isValidIsbn(normalizedIsbn)) {
            throw new InvalidBookException("Invalid ISBN format.");
        }

        int currentYear = java.time.Year.now().getValue();

        if (request.getPublicationYear() < 1 ||
                request.getPublicationYear() > currentYear) {
            throw new InvalidBookException("Invalid publication year.");
        }
    }

    @Override
    public BookResponseDto updateBook(BookUpdateRequestDto request) {

        // Check if book exists
        Book book = bookRepository.findById(request.getId())
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + request.getId()
                        )
                );

        // Validate book information
        validateBookUpdate(request);

        // Check duplicate ISBN
        String normalizedIsbn = normalizeIsbn(request.getIsbn());

        boolean duplicateIsbn = bookRepository.findByIsbn(normalizedIsbn)
                .filter(existingBook -> !existingBook.getId().equals(book.getId()))
                .isPresent();

        if (duplicateIsbn) {
            throw new DuplicateIsbnException(normalizedIsbn);
        }

        // Update book information
        book.setTitle(request.getTitle().trim());
        book.setAuthor(request.getAuthor().trim());
        book.setIsbn(normalizedIsbn);
        book.setPublicationYear(request.getPublicationYear());

        bookRepository.update(book);

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }

    @Override
    public void deleteBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + id
                        )
                );

        bookRepository.deleteById(book.getId());
    }
}
