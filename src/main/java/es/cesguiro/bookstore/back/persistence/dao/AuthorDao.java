package es.cesguiro.bookstore.back.persistence.dao;

import es.cesguiro.bookstore.back.persistence.dao.entity.AuthorEntity;

import java.util.Optional;

public interface AuthorDao {

    Optional<AuthorEntity> findById(long id);
}
