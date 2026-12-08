package es.cesguiro.bookstore.back.controller.mapper;

import es.cesguiro.bookstore.back.controller.dto.BookResponse;
import es.cesguiro.bookstore.back.domain.model.Author;
import es.cesguiro.bookstore.back.domain.model.Book;

public class BookMapper {

    public static BookResponse toResponse(Book book) {
        return new BookResponse(book.getIsbn(), book.getTitle(), book.getSynopsis(),
                book.getPageCount(), book.getPublicationDate(), book.getPrice(),
                book.getPublisher().getName(),
                book.getAuthors().stream().map(Author::getName).toList());
    }
}
