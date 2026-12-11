
package com.sana.datasource.library.memory;

import com.sana.datasource.library.BookRepository;
import com.sana.model.library.Book;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryBookRepository implements BookRepository {

    private final Map<Long, Book> books = new LinkedHashMap<>();

    @Override
    public void save(Book book) {

        if (books.putIfAbsent(book.getId(), book) != null) {
            throw new IllegalArgumentException(
                    "Book ID already exists"
            );
        }
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    @Override
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return books.values()
                .stream()
                .filter(book -> book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    @Override
    public boolean update(Book book) {
        if (!books.containsKey(book.getId())) {
            return false;
        }

        books.put(book.getId(), book);
        return true;
    }

    @Override
    public boolean deleteById(Long id) {
        return books.remove(id) != null;
    }
}
