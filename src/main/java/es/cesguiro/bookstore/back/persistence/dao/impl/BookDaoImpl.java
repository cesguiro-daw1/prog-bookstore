package es.cesguiro.bookstore.back.persistence.dao.impl;

import es.cesguiro.bookstore.back.persistence.dao.entity.AuthorEntity;
import es.cesguiro.bookstore.back.persistence.dao.entity.BookEntity;
import es.cesguiro.bookstore.back.persistence.dao.entity.PublisherEntity;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookDaoImpl implements BookDao {

    private final List<BookEntity> books;

    public BookDaoImpl() {
        PublisherEntity minotauro = new PublisherEntity(1, "Minotauro");
        PublisherEntity debolsillo = new PublisherEntity(2, "Debolsillo");

        AuthorEntity tolkien = new AuthorEntity(1, "J. R. R. Tolkien", "Británica", "Filólogo y escritor.");
        AuthorEntity pratchett = new AuthorEntity(2, "Terry Pratchett", "Británica", "Creador de Mundodisco.");
        AuthorEntity gaiman = new AuthorEntity(3, "Neil Gaiman", "Británica", "Autor de novelas y cómics.");
        AuthorEntity leGuin = new AuthorEntity(4, "Ursula K. Le Guin", "Estadounidense", "Autora de Terramar.");

        books = List.of(
                new BookEntity(1, "9788445000663", "El hobbit", "El viaje de Bilbo Bolsón.", 288,
                        LocalDate.of(1937, 9, 21), new BigDecimal("19.95"), 0,
                        minotauro, List.of(tolkien)),
                new BookEntity(2, "9788497596800", "Buenos presagios", "Un ángel y un demonio contra el fin del mundo.", 384,
                        LocalDate.of(1990, 5, 1), new BigDecimal("12.95"), 10,
                        debolsillo, List.of(pratchett, gaiman)),
                new BookEntity(3, "9788445077528", "Un mago de Terramar", "El aprendizaje del mago Ged.", 224,
                        LocalDate.of(1968, 11, 1), new BigDecimal("17.50"), 5,
                        minotauro, List.of(leGuin))
        );
    }

    @Override
    public List<BookEntity> findAll() {
        return books;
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
}
