package es.cesguiro.bookstore.persistence.dao.entity;

public record StockEntity(String isbn, int units, int deliveryDays) {}
