package es.cesguiro.bookstore.auth;

import java.util.Optional;

// Guarda el principal de la petición: cada hilo ve solo el suyo
public final class SecurityContextHolder {

    private static final ThreadLocal<UserPrincipal> CURRENT = new ThreadLocal<>();

    private SecurityContextHolder() {}

    public static void setPrincipal(UserPrincipal principal) {
        CURRENT.set(principal);
    }

    public static Optional<UserPrincipal> getPrincipal() {
        return Optional.ofNullable(CURRENT.get());
    }

    public static void clear() {
        CURRENT.remove();
    }
}
