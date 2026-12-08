package es.cesguiro.bookstore.controller.dto;

import es.cesguiro.bookstore.auth.Role;

// Sin passwordHash: nunca sale del servidor
public record UserResponse(long id, String username, Role role) {}
