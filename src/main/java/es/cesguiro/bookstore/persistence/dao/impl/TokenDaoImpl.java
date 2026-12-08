package es.cesguiro.bookstore.persistence.dao.impl;

import es.cesguiro.bookstore.persistence.dao.TokenDao;
import es.cesguiro.bookstore.persistence.dao.entity.TokenEntity;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TokenDaoImpl implements TokenDao {

    // Clave: el hash del token
    private final Map<String, TokenEntity> tokens = new ConcurrentHashMap<>();

    @Override
    public void save(TokenEntity token) {
        tokens.put(token.hash(), token);
    }

    @Override
    public Optional<TokenEntity> findByHash(String hash) {
        return Optional.ofNullable(tokens.get(hash));
    }

    @Override
    public void deleteByFamily(String familyId) {
        tokens.values().removeIf(token -> token.familyId().equals(familyId));
    }
}
