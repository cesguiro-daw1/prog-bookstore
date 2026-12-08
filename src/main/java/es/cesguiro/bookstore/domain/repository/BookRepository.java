package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Page;

import java.util.Optional;

public interface BookRepository {

    Page<Book> findPage(String title, int page, int size);

    Optional<Book> findByIsbn(String isbn);

    Book create(Book book);

    Book update(Book book);

    void delete(String isbn);
}
