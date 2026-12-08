package es.cesguiro.bookstore.back.persistence.repository.mapper;

import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.persistence.dao.entity.BookEntity;

public class BookEntityMapper {

    public static Book toDomain(BookEntity entity) {
        return new Book(entity.id(), entity.isbn(), entity.title(), entity.synopsis(),
                entity.pageCount(), entity.publicationDate(), entity.basePrice(),
                entity.discountPercentage(),
                PublisherEntityMapper.toDomain(entity.publisher()),
                entity.authors().stream().map(AuthorEntityMapper::toDomain).toList());
    }

    public static BookEntity toEntity(Book book) {
        return new BookEntity(book.getId(), book.getIsbn(), book.getTitle(), book.getSynopsis(),
                book.getPageCount(), book.getPublicationDate(), book.getBasePrice(),
                book.getDiscountPercentage(),
                PublisherEntityMapper.toEntity(book.getPublisher()),
                book.getAuthors().stream().map(AuthorEntityMapper::toEntity).toList());
    }
}
