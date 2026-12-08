package es.cesguiro.bookstore.controller.filter;

import es.cesguiro.bookstore.auth.UserPrincipal;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Optional;

// Averigua quién hace una petición. Cada implementación lee la credencial de un sitio
public interface AuthenticationResolver {

    Optional<UserPrincipal> resolve(HttpServletRequest request);
}
