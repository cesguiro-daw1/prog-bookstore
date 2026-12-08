package es.cesguiro.bookstore.domain.exception;

public class InvalidTokenException extends RuntimeException {

    public InvalidTokenException() {
        super("Token no válido o caducado");
    }
}
