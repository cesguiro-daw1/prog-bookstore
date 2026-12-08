package es.cesguiro.bookstore.back.persistence.repository.impl;

import es.cesguiro.bookstore.back.domain.model.Author;
import es.cesguiro.bookstore.back.domain.repository.AuthorRepository;
import es.cesguiro.bookstore.back.persistence.dao.AuthorDao;
import es.cesguiro.bookstore.back.persistence.repository.mapper.AuthorEntityMapper;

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
