package es.cesguiro.bookstore.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

// Novedad que envía la distribuidora: sin descuento, que lo decidimos nosotros
public record NewReleaseRequest(
        String isbn,
        String title,
        String synopsis,
        int pageCount,
        LocalDate publicationDate,
        BigDecimal basePrice,
        Long publisherId,
        List<Long> authorIds) {
}
