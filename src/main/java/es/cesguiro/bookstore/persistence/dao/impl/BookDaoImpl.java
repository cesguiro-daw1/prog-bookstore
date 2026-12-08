package es.cesguiro.bookstore.persistence.dao.impl;

import org.springframework.stereotype.Repository;
import es.cesguiro.bookstore.persistence.dao.entity.BookEntity;
import es.cesguiro.bookstore.persistence.dao.BookDao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookDaoImpl implements BookDao {

    private final List<BookEntity> books;

    public BookDaoImpl() {
        books = new ArrayList<>(List.of(
                new BookEntity(1, "9788445000663", "El hobbit", "El viaje de Bilbo Bolsón.", 288,
                        LocalDate.of(1937, 9, 21), new BigDecimal("19.95"), 0,
                        SampleData.MINOTAURO, List.of(SampleData.TOLKIEN)),
                new BookEntity(2, "9788497596800", "Buenos presagios", "Un ángel y un demonio contra el fin del mundo.", 384,
                        LocalDate.of(1990, 5, 1), new BigDecimal("12.95"), 10,
                        SampleData.DEBOLSILLO, List.of(SampleData.PRATCHETT, SampleData.GAIMAN)),
                new BookEntity(3, "9788445077528", "Un mago de Terramar", "El aprendizaje del mago Ged.", 224,
                        LocalDate.of(1968, 11, 1), new BigDecimal("17.50"), 5,
                        SampleData.MINOTAURO, List.of(SampleData.LE_GUIN))
        ));
    }

    @Override
    public List<BookEntity> findAll() {
        return List.copyOf(books);
    }

    @Override
    public Optional<BookEntity> findByIsbn(String isbn) {
        for (BookEntity book : books) {
            if (book.isbn().equals(isbn)) {
                return Optional.of(book);
            }
        }
        return Optional.empty();
    }

    @Override
    public BookEntity create(BookEntity book) {
        long id = books.stream().mapToLong(BookEntity::id).max().orElse(0) + 1;
        BookEntity created = new BookEntity(id, book.isbn(), book.title(), book.synopsis(),
                book.pageCount(), book.publicationDate(), book.basePrice(),
                book.discountPercentage(), book.publisher(), book.authors());
        books.add(created);
        return created;
    }
}
