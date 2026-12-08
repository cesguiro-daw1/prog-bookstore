package es.cesguiro.bookstore.back.persistence.dao.impl;

import es.cesguiro.bookstore.back.persistence.dao.BookDao;
import es.cesguiro.bookstore.back.persistence.dao.entity.AuthorEntity;
import es.cesguiro.bookstore.back.persistence.dao.entity.BookEntity;
import es.cesguiro.bookstore.back.persistence.dao.entity.PublisherEntity;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Un libro por línea, con los campos separados por tabuladores.
// Los autores van al final, cuatro campos por cada uno.
public class BookDaoFile implements BookDao {

    private static final String SEPARATOR = "\t";
    private static final int BOOK_FIELDS = 10;
    private static final int AUTHOR_FIELDS = 4;

    private final Path file;

    // Si el fichero no existe, se crea con los libros iniciales
    public BookDaoFile(Path file, List<BookEntity> initialBooks) {
        this.file = file;
        if (Files.notExists(file)) {
            save(initialBooks);
        }
    }

    @Override
    public List<BookEntity> findAll() {
        try {
            return Files.readAllLines(file).stream()
                    .map(this::toEntity)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Optional<BookEntity> findByIsbn(String isbn) {
        return findAll().stream()
                .filter(book -> book.isbn().equals(isbn))
                .findFirst();
    }

    @Override
    public BookEntity create(BookEntity book) {
        List<BookEntity> books = new ArrayList<>(findAll());
        long id = books.stream().mapToLong(BookEntity::id).max().orElse(0) + 1;
        BookEntity created = new BookEntity(id, book.isbn(), book.title(), book.synopsis(),
                book.pageCount(), book.publicationDate(), book.basePrice(),
                book.discountPercentage(), book.publisher(), book.authors());
        books.add(created);
        save(books);
        return created;
    }

    private void save(List<BookEntity> books) {
        try {
            Files.write(file, books.stream().map(this::toLine).toList());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private String toLine(BookEntity book) {
        List<String> fields = new ArrayList<>(List.of(
                String.valueOf(book.id()),
                clean(book.isbn()),
                clean(book.title()),
                clean(book.synopsis()),
                String.valueOf(book.pageCount()),
                book.publicationDate() == null ? "" : book.publicationDate().toString(),
                book.basePrice().toPlainString(),
                String.valueOf(book.discountPercentage()),
                String.valueOf(book.publisher().id()),
                clean(book.publisher().name())));
        for (AuthorEntity author : book.authors()) {
            fields.add(String.valueOf(author.id()));
            fields.add(clean(author.name()));
            fields.add(clean(author.nationality()));
            fields.add(clean(author.biography()));
        }
        return String.join(SEPARATOR, fields);
    }

    private BookEntity toEntity(String line) {
        // -1 conserva los campos vacíos del final
        String[] fields = line.split(SEPARATOR, -1);
        List<AuthorEntity> authors = new ArrayList<>();
        for (int i = BOOK_FIELDS; i < fields.length; i += AUTHOR_FIELDS) {
            authors.add(new AuthorEntity(Long.parseLong(fields[i]), fields[i + 1],
                    fields[i + 2], fields[i + 3]));
        }
        return new BookEntity(
                Long.parseLong(fields[0]),
                fields[1],
                fields[2],
                fields[3],
                Integer.parseInt(fields[4]),
                fields[5].isEmpty() ? null : LocalDate.parse(fields[5]),
                new BigDecimal(fields[6]),
                Integer.parseInt(fields[7]),
                new PublisherEntity(Long.parseLong(fields[8]), fields[9]),
                authors);
    }

    // El separador y los saltos de línea no pueden formar parte de un campo
    private String clean(String text) {
        return text == null ? "" : text.replaceAll("[\\t\\r\\n]", " ");
    }
}
