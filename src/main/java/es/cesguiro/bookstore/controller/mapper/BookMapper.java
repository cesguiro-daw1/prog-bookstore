package es.cesguiro.bookstore.controller.mapper;

import es.cesguiro.bookstore.controller.dto.AvailabilityResponse;
import es.cesguiro.bookstore.controller.dto.BookCreateRequest;
import es.cesguiro.bookstore.controller.dto.BookResponse;
import es.cesguiro.bookstore.controller.dto.BookSummaryResponse;
import es.cesguiro.bookstore.controller.dto.BookUpdateRequest;
import es.cesguiro.bookstore.controller.dto.PageResponse;
import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.domain.model.Availability;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Page;
import es.cesguiro.bookstore.domain.model.Publisher;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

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

    public static Book toDomain(String isbn, BookUpdateRequest request) {
        return toDomain(new BookCreateRequest(isbn, request.title(), request.synopsis(),
                request.pageCount(), request.publicationDate(), request.basePrice(),
                request.discountPercentage(), request.publisherId(), request.authorIds()));
    }

    public static BookSummaryResponse toSummaryResponse(Book book) {
        return new BookSummaryResponse(book.getIsbn(), book.getTitle(),
                book.getAuthors().stream().map(Author::getName).toList());
    }

    public static PageResponse<BookSummaryResponse> toPageResponse(Page<Book> page) {
        return new PageResponse<>(
                page.content().stream().map(BookMapper::toSummaryResponse).toList(),
                page.page(), page.size(), page.totalElements(), page.totalPages());
    }

    // Se usa al crear y al modificar: ahí no se pregunta a la distribuidora
    public static BookResponse toResponse(Book book) {
        return toResponse(book, Optional.empty());
    }

    public static BookResponse toResponse(Book book, Optional<Availability> availability) {
        return new BookResponse(book.getIsbn(), book.getTitle(), book.getSynopsis(),
                book.getPageCount(), book.getPublicationDate(), book.getPrice(),
                book.getPublisher().getName(),
                book.getAuthors().stream().map(Author::getName).toList(),
                availability.map(a -> new AvailabilityResponse(a.units(), a.deliveryDays()))
                        .orElse(null));
    }
}
