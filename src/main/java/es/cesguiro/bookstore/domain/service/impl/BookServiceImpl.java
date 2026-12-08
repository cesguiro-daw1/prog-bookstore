package es.cesguiro.bookstore.domain.service.impl;

import org.springframework.stereotype.Service;
import es.cesguiro.bookstore.domain.exception.BusinessException;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Page;
import es.cesguiro.bookstore.domain.model.Publisher;
import es.cesguiro.bookstore.domain.repository.AuthorRepository;
import es.cesguiro.bookstore.domain.repository.BookRepository;
import es.cesguiro.bookstore.domain.repository.PublisherRepository;
import es.cesguiro.bookstore.domain.service.BookService;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository,
                           PublisherRepository publisherRepository,
                           AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public Page<Book> findPage(String title, int page, int size) {
        return bookRepository.findPage(title, page, size);
    }

    @Override
    public Book findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe ningún libro con el ISBN " + isbn));
    }

    @Override
    public Book create(Book book) {
        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new BusinessException("Ya existe un libro con el ISBN " + book.getIsbn());
        }
        Publisher publisher = publisherRepository.findById(book.getPublisher().getId())
                .orElseThrow(() -> new BusinessException("La editorial no existe"));
        List<Author> authors = book.getAuthors().stream()
                .map(author -> authorRepository.findById(author.getId())
                        .orElseThrow(() -> new BusinessException("No existe el autor " + author.getId())))
                .toList();

        return bookRepository.create(book.withRelations(publisher, authors));
    }
}
