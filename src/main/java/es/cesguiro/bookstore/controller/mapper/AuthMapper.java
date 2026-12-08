package es.cesguiro.bookstore.controller.mapper;

import es.cesguiro.bookstore.controller.dto.TokenResponse;
import es.cesguiro.bookstore.domain.dto.TokenPair;

public class AuthMapper {

    public static TokenResponse toResponse(TokenPair tokens) {
        return new TokenResponse(tokens.accessToken(), tokens.refreshToken());
    }
}
