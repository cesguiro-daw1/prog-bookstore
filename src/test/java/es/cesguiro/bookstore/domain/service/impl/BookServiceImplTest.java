package es.cesguiro.bookstore.domain.service.impl;

import es.cesguiro.bookstore.domain.exception.BusinessException;
import es.cesguiro.bookstore.domain.exception.DistributorException;
import es.cesguiro.bookstore.domain.exception.ResourceNotFoundException;
import es.cesguiro.bookstore.domain.model.Author;
import es.cesguiro.bookstore.domain.model.Availability;
import es.cesguiro.bookstore.domain.model.Book;
import es.cesguiro.bookstore.domain.model.Publisher;
import es.cesguiro.bookstore.domain.repository.AuthorRepository;
import es.cesguiro.bookstore.domain.repository.AvailabilityRepository;
import es.cesguiro.bookstore.domain.repository.BookRepository;
import es.cesguiro.bookstore.domain.repository.PublisherRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    BookRepository bookRepository;
    @Mock
    PublisherRepository publisherRepository;
    @Mock
    AuthorRepository authorRepository;
    @Mock
    AvailabilityRepository availabilityRepository;

    @InjectMocks
    BookServiceImpl bookService;

    private final Book book = new Book(0, "9780134685991", "Effective Java", "...", 412,
            LocalDate.of(2018, 1, 6), new BigDecimal("40.00"), 10,
            new Publisher(1), List.of(new Author(1)));

    @Test
    void failsWithUnknownIsbn() {
        when(bookRepository.findByIsbn("9780000000000")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> bookService.findByIsbn("9780000000000"));
    }

    @Test
    void rejectsRepeatedIsbn() {
        when(bookRepository.findByIsbn(book.getIsbn())).thenReturn(Optional.of(book));

        assertThrows(BusinessException.class, () -> bookService.create(book));
        verify(bookRepository, never()).create(any());
    }

    @Test
    void rejectsUnknownPublisher() {
        when(bookRepository.findByIsbn(book.getIsbn())).thenReturn(Optional.empty());
        when(publisherRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () -> bookService.create(book));
        verify(bookRepository, never()).create(any());
    }

    @Test
    void rejectsUnknownAuthor() {
        when(bookRepository.findByIsbn(book.getIsbn())).thenReturn(Optional.empty());
        when(publisherRepository.findById(1)).thenReturn(Optional.of(new Publisher(1, "Addison-Wesley")));
        when(authorRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () -> bookService.create(book));
        verify(bookRepository, never()).create(any());
    }

    @Test
    void createsBookWithCompleteRelations() {
        when(bookRepository.findByIsbn(book.getIsbn())).thenReturn(Optional.empty());
        when(publisherRepository.findById(1)).thenReturn(Optional.of(new Publisher(1, "Addison-Wesley")));
        when(authorRepository.findById(1)).thenReturn(Optional.of(
                new Author(1, "Joshua Bloch", "Estadounidense", "...")));
        when(bookRepository.create(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Book created = bookService.create(book);

        assertEquals("Addison-Wesley", created.getPublisher().getName());
        assertEquals("Joshua Bloch", created.getAuthors().getFirst().getName());
    }

    @Test
    void returnsAvailability() {
        Availability availability = new Availability(12, 3);
        when(availabilityRepository.findByIsbn(book.getIsbn())).thenReturn(Optional.of(availability));

        assertEquals(Optional.of(availability), bookService.findAvailability(book.getIsbn()));
    }

    @Test
    void returnsEmptyAvailabilityWhenDistributorFails() {
        when(availabilityRepository.findByIsbn(book.getIsbn()))
                .thenThrow(new DistributorException(new RuntimeException()));

        assertTrue(bookService.findAvailability(book.getIsbn()).isEmpty());
    }
}
