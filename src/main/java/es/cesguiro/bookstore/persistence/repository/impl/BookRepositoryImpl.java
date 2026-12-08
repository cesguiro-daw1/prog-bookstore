package es.cesguiro.bookstore.persistence.repository.impl;

import org.springframework.stereotype.Repository;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Page;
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
    public Page<Book> findPage(String title, int page, int size) {
        List<Book> content = bookDao.findPage(title, page, size).stream()
                .map(BookEntityMapper::toDomain)
                .toList();
        return new Page<>(content, page, size, bookDao.count(title));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return bookDao.findByIsbn(isbn).map(BookEntityMapper::toDomain);
    }

    @Override
    public Book create(Book book) {
        return BookEntityMapper.toDomain(bookDao.create(BookEntityMapper.toEntity(book)));
    }

    @Override
    public Book update(Book book) {
        return BookEntityMapper.toDomain(bookDao.update(BookEntityMapper.toEntity(book)));
    }

    @Override
    public void delete(String isbn) {
        bookDao.delete(isbn);
    }
}
