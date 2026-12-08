package es.cesguiro.bookstore.back.controller;

import es.cesguiro.bookstore.back.controller.dto.Response;
import es.cesguiro.bookstore.back.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.domain.service.BookService;

import java.util.List;

public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public Response<List<Book>> findAll() {
        return new Response<>(true, "Listado de libros", bookService.findAll());
    }

    public Response<Book> findByIsbn(String isbn) {
        try {
            return new Response<>(true, "Libro encontrado", bookService.findByIsbn(isbn));
        } catch (ResourceNotFoundException e) {
            return new Response<>(false, e.getMessage(), null);
        }
    }
}
