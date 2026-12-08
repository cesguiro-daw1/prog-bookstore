package es.cesguiro.bookstore.persistence.dao.impl;

import es.cesguiro.bookstore.persistence.dao.BookDao;
import es.cesguiro.bookstore.persistence.dao.entity.BookEntity;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

// El bean es un singleton que atiende a la vez a varios clientes: estructuras concurrentes
@Repository
public class BookDaoImpl implements BookDao {

    private final Map<String, BookEntity> books = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong();

    public BookDaoImpl() {
        Stream.of(
                new BookEntity(1, "9788445000663", "El hobbit", "El viaje de Bilbo Bolsón.", 288,
                        LocalDate.of(1937, 9, 21), new BigDecimal("19.95"), 0,
                        SampleData.MINOTAURO, List.of(SampleData.TOLKIEN)),
                new BookEntity(2, "9788497596800", "Buenos presagios", "Un ángel y un demonio contra el fin del mundo.", 384,
                        LocalDate.of(1990, 5, 1), new BigDecimal("12.95"), 10,
                        SampleData.DEBOLSILLO, List.of(SampleData.PRATCHETT, SampleData.GAIMAN)),
                new BookEntity(3, "9788445077528", "Un mago de Terramar", "El aprendizaje del mago Ged.", 224,
                        LocalDate.of(1968, 11, 1), new BigDecimal("17.50"), 5,
                        SampleData.MINOTAURO, List.of(SampleData.LE_GUIN))
        ).forEach(book -> {
            books.put(book.isbn(), book);
            lastId.accumulateAndGet(book.id(), Math::max);
        });
    }

    @Override
    public List<BookEntity> findPage(String title, int page, int size) {
        return filterByTitle(title)
                .sorted(Comparator.comparing(BookEntity::title).thenComparing(BookEntity::isbn))
                .skip((long) page * size)
                .limit(size)
                .toList();
    }

    @Override
    public long count(String title) {
        return filterByTitle(title).count();
    }

    @Override
    public Optional<BookEntity> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    @Override
    public BookEntity create(BookEntity book) {
        BookEntity created = new BookEntity(lastId.incrementAndGet(), book.isbn(), book.title(),
                book.synopsis(), book.pageCount(), book.publicationDate(), book.basePrice(),
                book.discountPercentage(), book.publisher(), book.authors());
        books.put(created.isbn(), created);
        return created;
    }

    @Override
    public BookEntity update(BookEntity book) {
        return books.computeIfPresent(book.isbn(), (isbn, old) -> new BookEntity(old.id(), isbn,
                book.title(), book.synopsis(), book.pageCount(), book.publicationDate(),
                book.basePrice(), book.discountPercentage(), book.publisher(), book.authors()));
    }

    @Override
    public void delete(String isbn) {
        books.remove(isbn);
    }

    private Stream<BookEntity> filterByTitle(String title) {
        String text = title.toLowerCase();
        return books.values().stream()
                .filter(book -> book.title().toLowerCase().contains(text));
    }
}
