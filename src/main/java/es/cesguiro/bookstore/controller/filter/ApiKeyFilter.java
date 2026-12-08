package es.cesguiro.bookstore.controller.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Order(2)
@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    private final byte[] apiKey;
    private final ErrorWriter errorWriter;

    public ApiKeyFilter(@Value("${app.api-key}") String apiKey, ErrorWriter errorWriter) {
        if (apiKey.isBlank()) {
            throw new IllegalStateException("app.api-key is empty");
        }
        this.apiKey = apiKey.getBytes(StandardCharsets.UTF_8);
        this.errorWriter = errorWriter;
    }

    // Solo actúa en las rutas de la distribuidora
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !request.getServletPath().startsWith("/api/distributor/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String received = request.getHeader("X-API-Key");

        // isEqual tarda lo mismo acierte o falle: no da pistas sobre la clave
        if (received == null
                || !MessageDigest.isEqual(apiKey, received.getBytes(StandardCharsets.UTF_8))) {
            errorWriter.write(response, HttpStatus.UNAUTHORIZED, "Invalid API key");
            return;   // sin doFilter: la petición no llega al controller
        }
        filterChain.doFilter(request, response);
    }
}
