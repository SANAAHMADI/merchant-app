
package com.sana.service.library;

import com.sana.dto.library.book.BookCreateRequestDto;
import com.sana.dto.library.book.BookResponseDto;
import com.sana.dto.library.book.BookUpdateRequestDto;

import java.util.List;

public interface BookService {

    BookResponseDto registerBook(BookCreateRequestDto request);

    List<BookResponseDto> getAllBooks();

    void validateIsbnForRegistration(String isbn);

    BookResponseDto getBookById(Long id);

    BookResponseDto updateBook(BookUpdateRequestDto request);

    void deleteBook(Long id);
}
