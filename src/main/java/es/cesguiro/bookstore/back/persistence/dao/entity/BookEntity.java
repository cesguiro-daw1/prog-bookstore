package es.cesguiro.bookstore.back.persistence.dao.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record BookEntity(
        long id,
        String isbn,
        String title,
        String synopsis,
        int pageCount,
        LocalDate publicationDate,
        BigDecimal basePrice,
        int discountPercentage,
        PublisherEntity publisher,
        List<AuthorEntity> authors) {
}
