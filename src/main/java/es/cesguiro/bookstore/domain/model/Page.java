package es.cesguiro.bookstore.domain.model;

import java.util.List;

public record Page<T>(List<T> content, int page, int size, long totalElements) {

    public int totalPages() {
        return (int) Math.ceilDiv(totalElements, size);
    }
}
