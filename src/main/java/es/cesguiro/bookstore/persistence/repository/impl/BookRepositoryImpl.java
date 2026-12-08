package es.cesguiro.bookstore.persistence.repository.impl;

import org.springframework.stereotype.Repository;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.repository.BookRepository;
import es.cesguiro.bookstore.persistence.dao.BookDao;
import es.cesguiro.bookstore.persistence.repository.mapper.BookEntityMapper;

import java.util.List;
import java.util.Optional;

@Repository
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
