package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findById(long id);

    Optional<User> findByUsername(String username);
}
