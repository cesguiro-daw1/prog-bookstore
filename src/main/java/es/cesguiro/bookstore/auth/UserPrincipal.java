package es.cesguiro.bookstore.auth;

import java.security.Principal;

// Quién hace la petición. Solo lleva los datos de User necesarios
// para identificarlo y decidir permisos
public record UserPrincipal(long userId, Role role) implements Principal {

    @Override
    public String getName() {
        return String.valueOf(userId);
    }
}
