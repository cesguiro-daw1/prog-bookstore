package es.cesguiro.bookstore.json;

import java.time.Instant;

public record ApiError(int status, String message, Instant timestamp) {
}
