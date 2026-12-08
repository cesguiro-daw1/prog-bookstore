package es.cesguiro.bookstore.controller.filter;

import es.cesguiro.bookstore.domain.model.AuthenticatedUser;
import es.cesguiro.bookstore.domain.model.Role;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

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
        AuthenticatedUser user =
                (AuthenticatedUser) request.getAttribute(AuthenticationFilter.USER);

        // Sin usuario es una ruta que no pide token.
        // Todo lo que pide token (crear libros, por ejemplo) es solo de administración
        if (user != null && user.role() != Role.ADMIN) {
            errorWriter.write(response, HttpStatus.FORBIDDEN, "Access denied");
            return;
        }
        filterChain.doFilter(request, response);
    }
}
