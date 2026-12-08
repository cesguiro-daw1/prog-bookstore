package es.cesguiro.bookstore.controller;

import es.cesguiro.bookstore.controller.dto.BookResponse;
import es.cesguiro.bookstore.controller.dto.BookSummaryResponse;
import es.cesguiro.bookstore.controller.dto.PageResponse;
import es.cesguiro.bookstore.controller.mapper.BookMapper;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.service.BookService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;
    private final int defaultPageSize;

    public BookController(BookService bookService,
                          @Value("${app.books.page-size}") int defaultPageSize) {
        this.bookService = bookService;
        this.defaultPageSize = defaultPageSize;
    }

    @GetMapping
    public PageResponse<BookSummaryResponse> findAll(
            @RequestParam(defaultValue = "") String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) Integer size) {
        int pageSize = size == null ? defaultPageSize : size;
        if (page < 0 || pageSize < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid page or size");
        }
        return BookMapper.toPageResponse(bookService.findPage(title, page, pageSize));
    }

    @GetMapping("/{isbn}")
    public BookResponse findByIsbn(@PathVariable String isbn) {
        try {
            return BookMapper.toResponse(bookService.findByIsbn(isbn));
        } catch (ResourceNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
