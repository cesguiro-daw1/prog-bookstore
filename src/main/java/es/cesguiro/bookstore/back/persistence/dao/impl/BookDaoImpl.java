package es.cesguiro.bookstore.back.persistence.dao.impl;

import es.cesguiro.bookstore.back.domain.model.Author;
import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.domain.model.Publisher;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookDaoImpl implements BookDao {

    private final List<Book> books;

    public BookDaoImpl() {
        Publisher minotauro = new Publisher(1, "Minotauro");
        Publisher debolsillo = new Publisher(2, "Debolsillo");

        Author tolkien = new Author(1, "J. R. R. Tolkien", "Británica", "Filólogo y escritor.");
        Author pratchett = new Author(2, "Terry Pratchett", "Británica", "Creador de Mundodisco.");
        Author gaiman = new Author(3, "Neil Gaiman", "Británica", "Autor de novelas y cómics.");
        Author leGuin = new Author(4, "Ursula K. Le Guin", "Estadounidense", "Autora de Terramar.");

        books = List.of(
                new Book(1, "9788445000663", "El hobbit", "El viaje de Bilbo Bolsón.", 288,
                        LocalDate.of(1937, 9, 21), new BigDecimal("19.95"), 0,
                        minotauro, List.of(tolkien)),
                new Book(2, "9788497596800", "Buenos presagios", "Un ángel y un demonio contra el fin del mundo.", 384,
                        LocalDate.of(1990, 5, 1), new BigDecimal("12.95"), 10,
                        debolsillo, List.of(pratchett, gaiman)),
                new Book(3, "9788445077528", "Un mago de Terramar", "El aprendizaje del mago Ged.", 224,
                        LocalDate.of(1968, 11, 1), new BigDecimal("17.50"), 5,
                        minotauro, List.of(leGuin))
        );
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return Optional.of(book);
            }
        }
        return Optional.empty();
    }
}
