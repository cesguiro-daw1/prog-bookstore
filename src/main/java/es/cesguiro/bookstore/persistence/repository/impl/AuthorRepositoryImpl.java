package es.cesguiro.bookstore.persistence.repository.impl;

import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.domain.repository.AuthorRepository;
import es.cesguiro.bookstore.persistence.dao.AuthorDao;
import es.cesguiro.bookstore.persistence.repository.mapper.AuthorEntityMapper;

import java.util.Optional;

public class AuthorRepositoryImpl implements AuthorRepository {

    private final AuthorDao authorDao;

    public AuthorRepositoryImpl(AuthorDao authorDao) {
        this.authorDao = authorDao;
    }

    @Override
    public Optional<Author> findById(long id) {
        return authorDao.findById(id).map(AuthorEntityMapper::toDomain);
    }
}
