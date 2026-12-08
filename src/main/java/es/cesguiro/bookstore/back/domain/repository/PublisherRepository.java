package es.cesguiro.bookstore.back.domain.repository;

import es.cesguiro.bookstore.back.domain.model.Publisher;

import java.util.Optional;

public interface PublisherRepository {

    Optional<Publisher> findById(long id);
}
