package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.BookEntity;

import java.util.List;
import java.util.Optional;

public interface BookDao {

    // Libros cuyo título contiene el texto, ordenados por título; solo la página pedida
    List<BookEntity> findPage(String title, int page, int size);

    long count(String title);

    Optional<BookEntity> findByIsbn(String isbn);

    BookEntity create(BookEntity book);

    // Reemplaza el libro con ese ISBN y conserva su id
    BookEntity update(BookEntity book);

    void delete(String isbn);
}
