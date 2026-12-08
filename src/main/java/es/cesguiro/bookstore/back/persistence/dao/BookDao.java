package es.cesguiro.bookstore.back.persistence.dao;

import es.cesguiro.bookstore.back.domain.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookDao {

    List<Book> findAll();

    Optional<Book> findByIsbn(String isbn);
}
