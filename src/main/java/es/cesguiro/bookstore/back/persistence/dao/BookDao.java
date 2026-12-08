package es.cesguiro.bookstore.back.persistence.dao;

import es.cesguiro.bookstore.back.domain.model.Book;

import java.util.List;

public interface BookDao {

    List<Book> findAll();
}
