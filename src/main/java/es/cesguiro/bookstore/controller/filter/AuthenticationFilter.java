package es.cesguiro.bookstore.controller.filter;

import es.cesguiro.bookstore.domain.model.AuthenticatedUser;
import es.cesguiro.bookstore.domain.service.AuthService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Order(2)
@Component
public class AuthenticationFilter extends OncePerRequestFilter {

    // Nombre del atributo de la petición donde queda la identidad
    public static final String USER = "authenticatedUser";

    private static final String BEARER = "Bearer ";

    private final AuthService authService;
    private final ErrorWriter errorWriter;

    public AuthenticationFilter(AuthService authService, ErrorWriter errorWriter) {
        this.authService = authService;
        this.errorWriter = errorWriter;
    }

    // Rutas sin token. Todo lo demás lo exige
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        boolean publicCatalog = request.getMethod().equals("GET")
                && path.matches("/api/v1/books(/[^/]+)?");
        return publicCatalog
                || path.startsWith("/api/v1/auth/")
                || path.startsWith("/api/distributor/");   // usa API Key
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        Optional<AuthenticatedUser> user = header != null && header.startsWith(BEARER)
                ? authService.authenticate(header.substring(BEARER.length()))
                : Optional.empty();

        if (user.isEmpty()) {
            response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
            errorWriter.write(response, HttpStatus.UNAUTHORIZED, "Authentication required");
            return; // sin doFilter: la petición no llega al controller
        }

        request.setAttribute(USER, user.get());
        filterChain.doFilter(request, response);
    }
}
