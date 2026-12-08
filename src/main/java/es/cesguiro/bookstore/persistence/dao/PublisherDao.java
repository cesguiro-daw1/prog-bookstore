package es.cesguiro.bookstore.persistence.dao;

import es.cesguiro.bookstore.persistence.dao.entity.PublisherEntity;

import java.util.Optional;

public interface PublisherDao {

    Optional<PublisherEntity> findById(long id);
}
