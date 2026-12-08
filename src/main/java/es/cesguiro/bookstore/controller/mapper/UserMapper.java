package es.cesguiro.bookstore.controller.mapper;

import es.cesguiro.bookstore.controller.dto.UserResponse;
import es.cesguiro.bookstore.domain.model.User;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getRole());
    }
}
