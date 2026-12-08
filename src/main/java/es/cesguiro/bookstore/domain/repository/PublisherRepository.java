package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.Publisher;

import java.util.Optional;

public interface PublisherRepository {

    Optional<Publisher> findById(long id);
}
