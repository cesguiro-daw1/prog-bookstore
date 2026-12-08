package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.StockEntity;

import java.util.Optional;

public interface StockDao {

    Optional<StockEntity> findByIsbn(String isbn);
}
