package es.cesguiro.bookstore.domain.model;

import es.cesguiro.bookstore.domain.exception.BusinessException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

public class Book {

    private static final int MAX_DISCOUNT = 50;
    private static final BigDecimal MAX_PRICE = new BigDecimal("10000");

    private final long id;
    private final String isbn;
    private final String title;
    private final String synopsis;
    private final int pageCount;
    private final LocalDate publicationDate;
    private final BigDecimal basePrice;
    private final int discountPercentage;
    private final Publisher publisher;
    private final List<Author> authors;

    public Book(long id, String isbn, String title, String synopsis, int pageCount,
                LocalDate publicationDate, BigDecimal basePrice, int discountPercentage,
                Publisher publisher, List<Author> authors) {
        if (isbn == null || isbn.isBlank()) {
            throw new BusinessException("El ISBN es obligatorio");
        }
        if (!hasValidCheckDigit(isbn)) {
            throw new BusinessException("El ISBN " + isbn + " no es un ISBN-13 válido");
        }
        if (title == null || title.isBlank()) {
            throw new BusinessException("El título es obligatorio");
        }
        if (basePrice == null) {
            throw new BusinessException("El precio base es obligatorio");
        }
        // Con un precio como 1e100000000, mostrar el libro agota la memoria
        if (basePrice.signum() < 0 || basePrice.scale() > 2 || basePrice.compareTo(MAX_PRICE) > 0) {
            throw new BusinessException("El precio base debe estar entre 0 y " + MAX_PRICE + ", con 2 decimales");
        }
        if (pageCount < 1) {
            throw new BusinessException("El número de páginas debe ser positivo");
        }
        if (publisher == null) {
            throw new BusinessException("La editorial es obligatoria");
        }
        if (discountPercentage < 0 || discountPercentage > MAX_DISCOUNT) {
            throw new BusinessException("El descuento debe estar entre 0 y " + MAX_DISCOUNT + " %");
        }
        if (authors == null || authors.isEmpty()) {
            throw new BusinessException("El libro necesita al menos un autor");
        }
        if (authors.stream().map(Author::getId).distinct().count() < authors.size()) {
            throw new BusinessException("Hay autores repetidos");
        }
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.synopsis = synopsis;
        this.pageCount = pageCount;
        this.publicationDate = publicationDate;
        this.basePrice = basePrice;
        this.discountPercentage = discountPercentage;
        this.publisher = publisher;
        this.authors = List.copyOf(authors);
    }

    // ISBN-13: la suma de los dígitos, multiplicados por 1 y 3 alternativamente, es múltiplo de 10
    private static boolean hasValidCheckDigit(String isbn) {
        if (!isbn.matches("\\d{13}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < isbn.length(); i++) {
            int digit = Character.digit(isbn.charAt(i), 10);
            sum += i % 2 == 0 ? digit : digit * 3;
        }
        return sum % 10 == 0;
    }

    // Copia del libro con la editorial y los autores completos
    public Book withRelations(Publisher publisher, List<Author> authors) {
        return new Book(id, isbn, title, synopsis, pageCount, publicationDate,
                basePrice, discountPercentage, publisher, authors);
    }

    public long getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public int getPageCount() {
        return pageCount;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }

    public Publisher getPublisher() {
        return publisher;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public BigDecimal getPrice() {
        return basePrice
                .multiply(BigDecimal.valueOf(100 - discountPercentage))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return "Book{id=" + id + ", isbn='" + isbn + "', title='" + title + "', synopsis='" + synopsis
                + "', pageCount=" + pageCount + ", publicationDate=" + publicationDate
                + ", basePrice=" + basePrice + ", discountPercentage=" + discountPercentage
                + ", publisher=" + publisher + ", authors=" + authors + "}";
    }
}
