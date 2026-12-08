package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.AuthorEntity;

import java.util.Optional;

public interface AuthorDao {

    Optional<AuthorEntity> findById(long id);
}
