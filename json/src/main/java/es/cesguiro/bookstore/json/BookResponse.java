package es.cesguiro.bookstore.json;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record BookResponse(
        String isbn,
        String title,
        String synopsis,
        @JsonProperty("page_count") int pageCount,
        LocalDate publicationDate,
        BigDecimal price,
        String publisher,
        List<String> authors) {
}
