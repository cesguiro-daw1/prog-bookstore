package es.cesguiro.bookstore.persistence.repository.mapper;

import es.cesguiro.bookstore.domain.model.AuthToken;
import es.cesguiro.bookstore.domain.model.TokenType;
import es.cesguiro.bookstore.persistence.dao.entity.TokenEntity;

public class TokenEntityMapper {

    public static AuthToken toDomain(TokenEntity token) {
        return new AuthToken(token.hash(), TokenType.valueOf(token.type()), token.familyId(),
                token.userId(), token.expiresAt(), token.consumed());
    }

    public static TokenEntity toEntity(AuthToken token) {
        return new TokenEntity(token.hash(), token.type().name(), token.familyId(),
                token.userId(), token.expiresAt(), token.consumed());
    }
}
