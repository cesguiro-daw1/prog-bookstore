package es.cesguiro.bookstore.back.controller.mapper;

import es.cesguiro.bookstore.back.controller.dto.BookCreateRequest;
import es.cesguiro.bookstore.back.controller.dto.BookResponse;
import es.cesguiro.bookstore.back.domain.model.Author;
import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.domain.model.Publisher;

import java.util.List;
import java.util.Objects;

public class BookMapper {

    public static Book toDomain(BookCreateRequest request) {
        Publisher publisher = request.publisherId() == null
                ? null : new Publisher(request.publisherId());
        List<Long> authorIds = request.authorIds() == null ? List.of() : request.authorIds();
        return new Book(0, request.isbn(), request.title(), request.synopsis(),
                request.pageCount(), request.publicationDate(), request.basePrice(),
                request.discountPercentage(),
                publisher,
                authorIds.stream().filter(Objects::nonNull).map(Author::new).toList());
    }

    public static BookResponse toResponse(Book book) {
        return new BookResponse(book.getIsbn(), book.getTitle(), book.getSynopsis(),
                book.getPageCount(), book.getPublicationDate(), book.getPrice(),
                book.getPublisher().getName(),
                book.getAuthors().stream().map(Author::getName).toList());
    }
}
