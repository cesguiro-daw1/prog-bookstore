package es.cesguiro.bookstore.back.domain.repository;

import es.cesguiro.bookstore.back.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findByIsbn(String isbn);

    Book create(Book book);
}
