package es.cesguiro.bookstore.domain.service;

import es.cesguiro.bookstore.auth.UserPrincipal;
import es.cesguiro.bookstore.domain.dto.TokenPair;

import java.util.Optional;

public interface AuthService {

    TokenPair login(String username, String password);

    Optional<UserPrincipal> authenticate(String accessToken);
}
