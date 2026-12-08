package es.cesguiro.bookstore.persistence.dao.impl;

import es.cesguiro.bookstore.persistence.dao.UserDao;
import es.cesguiro.bookstore.persistence.dao.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserDaoImpl implements UserDao {

    private final List<UserEntity> users = List.of(
            // contraseña: admin1234
            new UserEntity(1, "admin", "$2a$10$3Loh/Uko7qHQBZHVcViVMuVxf/5MwftIgmlN2fFFi6pyfDRRANGZG", "ADMIN"),
            // contraseña: ana1234
            new UserEntity(2, "ana", "$2a$10$z0I0cuzS3k742HEfTey0teAQoQ7kzoFIoA8v95VYhkgDBn8N7H656", "USER"));

    @Override
    public Optional<UserEntity> findById(long id) {
        return users.stream().filter(user -> user.id() == id).findFirst();
    }

    @Override
    public Optional<UserEntity> findByUsername(String username) {
        return users.stream().filter(user -> user.username().equals(username)).findFirst();
    }
}
