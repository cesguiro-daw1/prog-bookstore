package es.cesguiro.bookstore.back.persistence.repository;

import es.cesguiro.bookstore.back.domain.model.Book;

import java.util.List;

public interface BookRepository {

    List<Book> findAll();
}
