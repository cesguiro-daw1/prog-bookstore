package es.cesguiro.bookstore.persistence.repository.mapper;

import es.cesguiro.bookstore.domain.model.Role;
import es.cesguiro.bookstore.domain.model.User;
import es.cesguiro.bookstore.persistence.dao.entity.UserEntity;

public class UserEntityMapper {

    public static User toDomain(UserEntity user) {
        return new User(user.id(), user.username(), user.passwordHash(), Role.valueOf(user.role()));
    }
}
