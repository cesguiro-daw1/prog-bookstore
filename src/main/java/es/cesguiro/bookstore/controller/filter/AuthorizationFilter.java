package es.cesguiro.bookstore.controller.filter;

import es.cesguiro.bookstore.auth.Role;
import es.cesguiro.bookstore.auth.SecurityContextHolder;
import es.cesguiro.bookstore.auth.UserPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Order(3)
@Component
public class AuthorizationFilter extends OncePerRequestFilter {

    private final ErrorWriter errorWriter;

    public AuthorizationFilter(ErrorWriter errorWriter) {
        this.errorWriter = errorWriter;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        Optional<UserPrincipal> principal = SecurityContextHolder.getPrincipal();

        // Sin principal es una ruta que no pide token
        if (principal.isPresent() && !isAllowed(request, principal.get().role())) {
            errorWriter.write(response, HttpStatus.FORBIDDEN, "Access denied");
            return;
        }
        filterChain.doFilter(request, response);
    }

    // Reglas de las rutas que piden token
    private boolean isAllowed(HttpServletRequest request, Role role) {
        if (request.getMethod().equals("GET")
                && request.getServletPath().equals("/api/v1/users/me")) {
            return true;              // cualquier usuario autenticado
        }
        return role == Role.ADMIN;    // todo lo demás, como crear libros
    }
}
