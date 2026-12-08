package es.cesguiro.bookstore.back.domain.service.impl;

import es.cesguiro.bookstore.back.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.domain.service.BookService;
import es.cesguiro.bookstore.back.persistence.repository.BookRepository;

import java.util.List;

public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Book findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado"));
    }
}
