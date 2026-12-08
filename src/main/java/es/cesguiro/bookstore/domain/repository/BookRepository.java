package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findByIsbn(String isbn);

    Book create(Book book);
}
