package es.cesguiro.bookstore.controller;

import es.cesguiro.bookstore.controller.dto.NewReleaseRequest;
import es.cesguiro.bookstore.controller.mapper.NewReleaseMapper;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

// Lo que usa la distribuidora: mismo service, contrato propio
@RestController
@RequestMapping("/api/distributor/v1/books")
public class DistributorBookController {

    private final BookService bookService;

    public DistributorBookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody NewReleaseRequest request) {
        Book created = bookService.create(NewReleaseMapper.toDomain(request));
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/v1/books/{isbn}")
                .build(created.getIsbn());
        return ResponseEntity.created(location).build();
    }
}
