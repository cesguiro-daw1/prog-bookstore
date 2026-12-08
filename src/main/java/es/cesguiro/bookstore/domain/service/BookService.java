package es.cesguiro.bookstore.domain.service;

import es.cesguiro.bookstore.domain.model.Availability;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Page;

import java.util.Optional;

public interface BookService {

    Page<Book> findPage(String title, int page, int size);

    Book findByIsbn(String isbn);

    Optional<Availability> findAvailability(String isbn);

    Book create(Book book);

    Book update(Book book);

    void delete(String isbn);
}
