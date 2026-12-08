package es.cesguiro.bookstore.persistence.dao.entity;

public record UserEntity(long id, String username, String passwordHash, String role) {}
