package es.cesguiro.bookstore.back.persistence.repository.impl;

import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.persistence.repository.BookRepository;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;

import java.util.List;
import java.util.Optional;

public class BookRepositoryImpl implements BookRepository {

    private final BookDao bookDao;

    public BookRepositoryImpl(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @Override
    public List<Book> findAll() {
        return bookDao.findAll();
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return bookDao.findByIsbn(isbn);
    }
}
