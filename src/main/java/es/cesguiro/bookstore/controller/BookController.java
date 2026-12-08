package es.cesguiro.bookstore.controller;

import org.springframework.web.bind.annotation.RestController;
import es.cesguiro.bookstore.controller.dto.BookCreateRequest;
import es.cesguiro.bookstore.controller.dto.BookResponse;
import es.cesguiro.bookstore.controller.dto.Response;
import es.cesguiro.bookstore.controller.mapper.BookMapper;
import es.cesguiro.bookstore.domain.exception.BusinessException;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.service.BookService;

import java.util.List;

@RestController
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public Response<List<BookResponse>> findAll() {
        List<BookResponse> books = bookService.findAll().stream()
                .map(BookMapper::toResponse)
                .toList();
        return new Response<>(true, "Listado de libros", books);
    }

    public Response<BookResponse> findByIsbn(String isbn) {
        try {
            Book book = bookService.findByIsbn(isbn);
            return new Response<>(true, "Libro encontrado", BookMapper.toResponse(book));
        } catch (ResourceNotFoundException e) {
            return new Response<>(false, e.getMessage(), null);
        }
    }

    public Response<BookResponse> create(BookCreateRequest request) {
        try {
            Book book = bookService.create(BookMapper.toDomain(request));
            return new Response<>(true, "Libro creado", BookMapper.toResponse(book));
        } catch (BusinessException e) {
            return new Response<>(false, e.getMessage(), null);
        }
    }
}
