package es.cesguiro.bookstore.back.persistence.repository.impl;

import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.domain.repository.BookRepository;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;
import es.cesguiro.bookstore.back.persistence.repository.mapper.BookEntityMapper;

import java.util.List;
import java.util.Optional;

public class BookRepositoryImpl implements BookRepository {

    private final BookDao bookDao;

    public BookRepositoryImpl(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @Override
    public List<Book> findAll() {
        return bookDao.findAll().stream()
                .map(BookEntityMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return bookDao.findByIsbn(isbn).map(BookEntityMapper::toDomain);
    }

    @Override
    public Book create(Book book) {
        return BookEntityMapper.toDomain(bookDao.create(BookEntityMapper.toEntity(book)));
    }
}
