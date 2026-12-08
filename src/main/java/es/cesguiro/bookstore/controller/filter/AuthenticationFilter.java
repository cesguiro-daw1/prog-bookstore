package es.cesguiro.bookstore.controller.filter;

import es.cesguiro.bookstore.auth.SecurityContextHolder;
import es.cesguiro.bookstore.auth.UserPrincipal;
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

    private final AuthenticationResolver authenticationResolver;
    private final ErrorWriter errorWriter;

    public AuthenticationFilter(AuthenticationResolver authenticationResolver,
                                ErrorWriter errorWriter) {
        this.authenticationResolver = authenticationResolver;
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
        Optional<UserPrincipal> principal = authenticationResolver.resolve(request);

        if (principal.isEmpty()) {
            response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
            errorWriter.write(response, HttpStatus.UNAUTHORIZED, "Authentication required");
            return; // sin doFilter: la petición no llega al controller
        }

        SecurityContextHolder.setPrincipal(principal.get());
        try {
            filterChain.doFilter(request, response);
        } finally {
            SecurityContextHolder.clear();   // el hilo se reutiliza en otras peticiones
        }
    }
}
