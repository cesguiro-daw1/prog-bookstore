package es.cesguiro.bookstore.controller.dto;

import java.util.List;

public record BookSummaryResponse(String isbn, String title, List<String> authors) {
}
