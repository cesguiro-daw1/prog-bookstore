package es.cesguiro.bookstore.back.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record BookCreateRequest(
        String isbn,
        String title,
        String synopsis,
        int pageCount,
        LocalDate publicationDate,
        BigDecimal basePrice,
        int discountPercentage,
        Long publisherId,
        List<Long> authorIds) {
}
