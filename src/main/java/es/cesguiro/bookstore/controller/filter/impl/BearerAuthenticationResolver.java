package es.cesguiro.bookstore.controller.filter.impl;

import es.cesguiro.bookstore.auth.UserPrincipal;
import es.cesguiro.bookstore.controller.filter.AuthenticationResolver;
import es.cesguiro.bookstore.domain.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

import java.util.Optional;

// Token en la cabecera Authorization: Bearer <token>
@Component
public class BearerAuthenticationResolver implements AuthenticationResolver {

    private static final String BEARER = "Bearer ";

    private final AuthService authService;

    public BearerAuthenticationResolver(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public Optional<UserPrincipal> resolve(HttpServletRequest request) {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        return header != null && header.startsWith(BEARER)
                ? authService.authenticate(header.substring(BEARER.length()))
                : Optional.empty();
    }
}
