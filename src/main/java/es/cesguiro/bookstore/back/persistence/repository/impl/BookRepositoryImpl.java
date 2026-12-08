package es.cesguiro.bookstore.back.persistence.repository.impl;

import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.persistence.repository.BookRepository;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;
import es.cesguiro.bookstore.back.persistence.dao.impl.BookDaoImpl;

import java.util.List;

public class BookRepositoryImpl implements BookRepository {

    private final BookDao bookDao = new BookDaoImpl();

    @Override
    public List<Book> findAll() {
        return bookDao.findAll();
    }
}
