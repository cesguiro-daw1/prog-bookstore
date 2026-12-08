package es.cesguiro.bookstore.persistence.repository.impl;

import es.cesguiro.bookstore.domain.model.User;
import es.cesguiro.bookstore.domain.repository.UserRepository;
import es.cesguiro.bookstore.persistence.dao.UserDao;
import es.cesguiro.bookstore.persistence.repository.mapper.UserEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserDao userDao;

    public UserRepositoryImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public Optional<User> findById(long id) {
        return userDao.findById(id).map(UserEntityMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userDao.findByUsername(username).map(UserEntityMapper::toDomain);
    }
}
