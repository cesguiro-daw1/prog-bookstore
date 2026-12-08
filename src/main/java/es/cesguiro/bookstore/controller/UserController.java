package es.cesguiro.bookstore.controller;

import es.cesguiro.bookstore.controller.dto.UserResponse;
import es.cesguiro.bookstore.controller.mapper.UserMapper;
import es.cesguiro.bookstore.domain.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Fuera de /api/v1/auth/: esta ruta sí pide token
    @GetMapping("/me")
    public UserResponse me() {
        return UserMapper.toResponse(userService.findCurrent());
    }
}
