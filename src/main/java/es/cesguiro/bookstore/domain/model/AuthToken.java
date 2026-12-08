package es.cesguiro.bookstore.domain.model;

import java.time.Instant;

public record AuthToken(String hash, TokenType type, String familyId, long userId,
                        Instant expiresAt, boolean consumed) {

    public AuthToken consume() {
        return new AuthToken(hash, type, familyId, userId, expiresAt, true);
    }
}
