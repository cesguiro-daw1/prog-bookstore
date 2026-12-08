package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.AuthToken;

import java.util.Optional;

public interface TokenRepository {

    void save(AuthToken token);

    Optional<AuthToken> findByHash(String hash);

    void deleteByFamily(String familyId);
}
