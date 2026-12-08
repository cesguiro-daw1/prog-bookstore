package es.cesguiro.bookstore.domain.repository;

import es.cesguiro.bookstore.domain.model.Author;

import java.util.Optional;

public interface AuthorRepository {

    Optional<Author> findById(long id);
}
