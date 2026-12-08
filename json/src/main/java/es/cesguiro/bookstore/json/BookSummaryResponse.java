package es.cesguiro.bookstore.json;

import java.util.List;

public record BookSummaryResponse(String isbn, String title, List<String> authors) {
}
