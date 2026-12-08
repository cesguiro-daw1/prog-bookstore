package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.TokenEntity;

import java.util.Optional;

public interface TokenDao {

    void save(TokenEntity token);

    Optional<TokenEntity> findByHash(String hash);

    void deleteByFamily(String familyId);
}
