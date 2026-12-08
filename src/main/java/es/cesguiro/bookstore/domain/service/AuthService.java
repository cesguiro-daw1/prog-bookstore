package es.cesguiro.bookstore.domain.service;

import es.cesguiro.bookstore.domain.dto.TokenPair;

public interface AuthService {

    TokenPair login(String username, String password);
}
