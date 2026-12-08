package es.cesguiro.bookstore.back.domain.repository;

import es.cesguiro.bookstore.back.domain.model.Author;

import java.util.Optional;

public interface AuthorRepository {

    Optional<Author> findById(long id);
}
