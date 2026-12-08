package es.cesguiro.bookstore.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record BookResponse(
        String isbn,
        String title,
        String synopsis,
        int pageCount,
        LocalDate publicationDate,
        BigDecimal price,
        String publisher,
        List<String> authors,
        AvailabilityResponse availability) {
}
