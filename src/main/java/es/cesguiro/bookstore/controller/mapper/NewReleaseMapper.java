package es.cesguiro.bookstore.controller.mapper;

import es.cesguiro.bookstore.controller.dto.NewReleaseRequest;
import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Publisher;

import java.util.List;
import java.util.Objects;

public class NewReleaseMapper {

    public static Book toDomain(NewReleaseRequest request) {
        Publisher publisher = request.publisherId() == null
                ? null : new Publisher(request.publisherId());
        List<Long> authorIds = request.authorIds() == null ? List.of() : request.authorIds();
        return new Book(0, request.isbn(), request.title(), request.synopsis(),
                request.pageCount(), request.publicationDate(), request.basePrice(),
                0,                                     // las novedades entran sin descuento
                publisher,
                authorIds.stream().filter(Objects::nonNull).map(Author::new).toList());
    }
}
