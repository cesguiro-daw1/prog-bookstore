package es.cesguiro.bookstore.back.persistence.dao;

import es.cesguiro.bookstore.back.persistence.dao.entity.PublisherEntity;

import java.util.Optional;

public interface PublisherDao {

    Optional<PublisherEntity> findById(long id);
}
