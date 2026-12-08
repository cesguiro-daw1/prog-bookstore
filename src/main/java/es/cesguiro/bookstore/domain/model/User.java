package es.cesguiro.bookstore.domain.model;

public record User(long id, String username, String passwordHash, Role role) {}
