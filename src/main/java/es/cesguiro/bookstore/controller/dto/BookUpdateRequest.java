package es.cesguiro.bookstore.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

// Como BookCreateRequest, sin el ISBN: va en la URL
public record BookUpdateRequest(
        String title,
        String synopsis,
        int pageCount,
        LocalDate publicationDate,
        BigDecimal basePrice,
        int discountPercentage,
        Long publisherId,
        List<Long> authorIds) {
}
