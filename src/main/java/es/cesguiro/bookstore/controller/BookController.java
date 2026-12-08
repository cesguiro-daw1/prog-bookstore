package es.cesguiro.bookstore.controller;

import es.cesguiro.bookstore.controller.dto.BookCreateRequest;
import es.cesguiro.bookstore.controller.dto.BookResponse;
import es.cesguiro.bookstore.controller.dto.BookSummaryResponse;
import es.cesguiro.bookstore.controller.dto.BookUpdateRequest;
import es.cesguiro.bookstore.controller.dto.PageResponse;
import es.cesguiro.bookstore.controller.mapper.BookMapper;
import es.cesguiro.bookstore.domain.exception.BusinessException;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.service.BookService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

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

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody BookCreateRequest request) {
        try {
            Book created = bookService.create(BookMapper.toDomain(request));
            URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{isbn}")
                    .build(created.getIsbn());
            return ResponseEntity.created(location).body(BookMapper.toResponse(created));
        } catch (BusinessException e) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
        }
    }

    @PutMapping("/{isbn}")
    public BookResponse update(@PathVariable String isbn, @RequestBody BookUpdateRequest request) {
        try {
            return BookMapper.toResponse(bookService.update(BookMapper.toDomain(isbn, request)));
        } catch (ResourceNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        } catch (BusinessException e) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
        }
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> delete(@PathVariable String isbn) {
        try {
            bookService.delete(isbn);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
