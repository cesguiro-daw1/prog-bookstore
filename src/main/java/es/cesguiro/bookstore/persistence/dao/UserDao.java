package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.UserEntity;

import java.util.Optional;

public interface UserDao {

    Optional<UserEntity> findById(long id);

    Optional<UserEntity> findByUsername(String username);
}
