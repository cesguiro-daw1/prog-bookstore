package es.cesguiro.bookstore.persistence.repository.impl;

import es.cesguiro.bookstore.domain.model.AuthToken;
import es.cesguiro.bookstore.domain.repository.TokenRepository;
import es.cesguiro.bookstore.persistence.dao.TokenDao;
import es.cesguiro.bookstore.persistence.repository.mapper.TokenEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class TokenRepositoryImpl implements TokenRepository {

    private final TokenDao tokenDao;

    public TokenRepositoryImpl(TokenDao tokenDao) {
        this.tokenDao = tokenDao;
    }

    @Override
    public void save(AuthToken token) {
        tokenDao.save(TokenEntityMapper.toEntity(token));
    }

    @Override
    public Optional<AuthToken> findByHash(String hash) {
        return tokenDao.findByHash(hash).map(TokenEntityMapper::toDomain);
    }

    @Override
    public void deleteByFamily(String familyId) {
        tokenDao.deleteByFamily(familyId);
    }
}
