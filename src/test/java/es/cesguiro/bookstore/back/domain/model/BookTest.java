package es.cesguiro.bookstore.back.domain.model;

import es.cesguiro.bookstore.back.domain.exception.BusinessException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookTest {

    private static final String ISBN = "9780134685991";
    private static final String TITLE = "Effective Java";
    private static final BigDecimal BASE_PRICE = new BigDecimal("40.00");
    private static final Publisher PUBLISHER = new Publisher(1);
    private static final List<Author> AUTHORS = List.of(new Author(1));

    private Book book(String isbn, String title, BigDecimal basePrice, int discount,
                      Publisher publisher, List<Author> authors) {
        return new Book(1, isbn, title, "...", 412, LocalDate.of(2018, 1, 6),
                basePrice, discount, publisher, authors);
    }

    private Book bookWithDiscount(int discount) {
        return book(ISBN, TITLE, BASE_PRICE, discount, PUBLISHER, AUTHORS);
    }

    @Test
    void calculatesPriceWithDiscount() {
        assertEquals(new BigDecimal("30.00"), bookWithDiscount(25).getPrice());
    }

    @Test
    void acceptsDiscountLimits() {
        assertDoesNotThrow(() -> bookWithDiscount(0));
        assertDoesNotThrow(() -> bookWithDiscount(50));
    }

    @Test
    void rejectsDiscountOutOfRange() {
        assertThrows(BusinessException.class, () -> bookWithDiscount(-1));
        assertThrows(BusinessException.class, () -> bookWithDiscount(51));
    }

    @Test
    void rejectsMissingIsbn() {
        assertThrows(BusinessException.class,
                () -> book(null, TITLE, BASE_PRICE, 0, PUBLISHER, AUTHORS));
    }

    @Test
    void rejectsIsbnWithWrongCheckDigit() {
        assertThrows(BusinessException.class,
                () -> book("9780134685990", TITLE, BASE_PRICE, 0, PUBLISHER, AUTHORS));
    }

    @Test
    void rejectsIsbnThatIsNotThirteenDigits() {
        assertThrows(BusinessException.class,
                () -> book("978-0134685991", TITLE, BASE_PRICE, 0, PUBLISHER, AUTHORS));
    }

    @Test
    void rejectsBlankTitle() {
        assertThrows(BusinessException.class,
                () -> book(ISBN, " ", BASE_PRICE, 0, PUBLISHER, AUTHORS));
    }

    @Test
    void rejectsMissingBasePrice() {
        assertThrows(BusinessException.class,
                () -> book(ISBN, TITLE, null, 0, PUBLISHER, AUTHORS));
    }

    @Test
    void rejectsBookWithoutPublisher() {
        assertThrows(BusinessException.class,
                () -> book(ISBN, TITLE, BASE_PRICE, 0, null, AUTHORS));
    }

    @Test
    void rejectsBookWithoutAuthors() {
        assertThrows(BusinessException.class,
                () -> book(ISBN, TITLE, BASE_PRICE, 0, PUBLISHER, List.of()));
    }

    @Test
    void rejectsRepeatedAuthors() {
        assertThrows(BusinessException.class,
                () -> book(ISBN, TITLE, BASE_PRICE, 0, PUBLISHER,
                        List.of(new Author(1), new Author(1))));
    }
}
