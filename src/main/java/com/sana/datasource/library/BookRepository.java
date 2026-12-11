
package com.sana.datasource.library;

import com.sana.model.library.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    void save(Book book);

    List<Book> findAll();

    Optional<Book> findById(Long id);

    Optional<Book> findByIsbn(String isbn);

    boolean update(Book book);

    boolean deleteById(Long id);
}
