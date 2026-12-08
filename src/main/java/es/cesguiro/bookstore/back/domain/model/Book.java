package es.cesguiro.bookstore.back.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Book {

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
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.synopsis = synopsis;
        this.pageCount = pageCount;
        this.publicationDate = publicationDate;
        this.basePrice = basePrice;
        this.discountPercentage = discountPercentage;
        this.publisher = publisher;
        this.authors = authors;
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

    @Override
    public String toString() {
        return "Book{id=" + id + ", isbn='" + isbn + "', title='" + title + "', synopsis='" + synopsis
                + "', pageCount=" + pageCount + ", publicationDate=" + publicationDate
                + ", basePrice=" + basePrice + ", discountPercentage=" + discountPercentage
                + ", publisher=" + publisher + ", authors=" + authors + "}";
    }
}
