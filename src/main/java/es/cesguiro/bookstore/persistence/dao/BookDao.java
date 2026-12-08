package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.BookEntity;

import java.util.List;
import java.util.Optional;

public interface BookDao {

    List<BookEntity> findAll();

    Optional<BookEntity> findByIsbn(String isbn);

    BookEntity create(BookEntity book);
}
