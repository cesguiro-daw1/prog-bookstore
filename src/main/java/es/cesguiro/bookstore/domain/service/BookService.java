package es.cesguiro.bookstore.domain.service;

import es.cesguiro.bookstore.domain.model.Book;

import java.util.List;

public interface BookService {

    List<Book> findAll();

    Book findByIsbn(String isbn);

    Book create(Book book);
}
