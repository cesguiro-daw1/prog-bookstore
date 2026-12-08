package es.cesguiro.bookstore.back.persistence.repository.mapper;

import es.cesguiro.bookstore.back.domain.model.Publisher;
import es.cesguiro.bookstore.back.persistence.dao.entity.PublisherEntity;

public class PublisherEntityMapper {

    public static Publisher toDomain(PublisherEntity entity) {
        return new Publisher(entity.id(), entity.name());
    }

    public static PublisherEntity toEntity(Publisher publisher) {
        return new PublisherEntity(publisher.getId(), publisher.getName());
    }
}
