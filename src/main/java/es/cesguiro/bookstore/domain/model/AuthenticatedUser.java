package es.cesguiro.bookstore.domain.model;

public record AuthenticatedUser(long userId, Role role) {}
