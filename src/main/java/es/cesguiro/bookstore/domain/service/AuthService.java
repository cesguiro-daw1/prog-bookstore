package es.cesguiro.bookstore.domain.service;

import es.cesguiro.bookstore.domain.dto.TokenPair;
import es.cesguiro.bookstore.domain.model.AuthenticatedUser;

import java.util.Optional;

public interface AuthService {

    TokenPair login(String username, String password);

    Optional<AuthenticatedUser> authenticate(String accessToken);
}
