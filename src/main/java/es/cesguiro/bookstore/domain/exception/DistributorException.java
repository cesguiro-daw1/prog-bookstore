package es.cesguiro.bookstore.domain.exception;

public class DistributorException extends RuntimeException {

    public DistributorException(Throwable cause) {
        super("No se ha podido consultar a la distribuidora", cause);
    }
}
