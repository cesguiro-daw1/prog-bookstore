package es.cesguiro.bookstore.domain.service.impl;

import org.springframework.stereotype.Service;
import es.cesguiro.bookstore.domain.exception.BusinessException;
import es.cesguiro.bookstore.domain.exception.DistributorException;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.domain.model.Availability;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Page;
import es.cesguiro.bookstore.domain.model.Publisher;
import es.cesguiro.bookstore.domain.repository.AuthorRepository;
import es.cesguiro.bookstore.domain.repository.AvailabilityRepository;
import es.cesguiro.bookstore.domain.repository.BookRepository;
import es.cesguiro.bookstore.domain.repository.PublisherRepository;
import es.cesguiro.bookstore.domain.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private static final Logger log = LoggerFactory.getLogger(BookServiceImpl.class);

    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;
    private final AuthorRepository authorRepository;
    private final AvailabilityRepository availabilityRepository;

    public BookServiceImpl(BookRepository bookRepository,
                           PublisherRepository publisherRepository,
                           AuthorRepository authorRepository,
                           AvailabilityRepository availabilityRepository) {
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
        this.authorRepository = authorRepository;
        this.availabilityRepository = availabilityRepository;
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
    public Optional<Availability> findAvailability(String isbn) {
        try {
            return availabilityRepository.findByIsbn(isbn);
        } catch (DistributorException e) {
            // Regla: si la distribuidora falla, el libro se muestra sin disponibilidad
            log.warn("Disponibilidad desconocida para {}", isbn, e);
            return Optional.empty();
        }
    }

    // synchronized: dos altas a la vez no pueden pasar la comprobación del ISBN
    @Override
    public synchronized Book create(Book book) {
        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new BusinessException("Ya existe un libro con el ISBN " + book.getIsbn());
        }
        return bookRepository.create(withRelations(book));
    }

    @Override
    public Book update(Book book) {
        findByIsbn(book.getIsbn());
        return bookRepository.update(withRelations(book));
    }

    @Override
    public void delete(String isbn) {
        findByIsbn(isbn);
        bookRepository.delete(isbn);
    }

    // Regla: la editorial y los autores deben existir
    private Book withRelations(Book book) {
        Publisher publisher = publisherRepository.findById(book.getPublisher().getId())
                .orElseThrow(() -> new BusinessException("La editorial no existe"));
        List<Author> authors = book.getAuthors().stream()
                .map(author -> authorRepository.findById(author.getId())
                        .orElseThrow(() -> new BusinessException("No existe el autor " + author.getId())))
                .toList();

        return book.withRelations(publisher, authors);
    }
}
