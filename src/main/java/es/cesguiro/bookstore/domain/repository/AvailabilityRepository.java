package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.Availability;

import java.util.Optional;

public interface AvailabilityRepository {

    Optional<Availability> findByIsbn(String isbn);
}
