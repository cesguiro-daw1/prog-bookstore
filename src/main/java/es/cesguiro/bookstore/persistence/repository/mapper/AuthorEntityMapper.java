package es.cesguiro.bookstore.persistence.repository.mapper;

import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.persistence.dao.entity.AuthorEntity;

public class AuthorEntityMapper {

    public static Author toDomain(AuthorEntity entity) {
        return new Author(entity.id(), entity.name(), entity.nationality(), entity.biography());
    }

    public static AuthorEntity toEntity(Author author) {
        return new AuthorEntity(author.getId(), author.getName(), author.getNationality(),
                author.getBiography());
    }
}
