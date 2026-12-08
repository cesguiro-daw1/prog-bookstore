package es.cesguiro.bookstore.front;

import es.cesguiro.bookstore.back.AppConfig;
import es.cesguiro.bookstore.back.BeanContainer;
import es.cesguiro.bookstore.back.controller.BookController;
import es.cesguiro.bookstore.back.controller.dto.BookCreateRequest;
import es.cesguiro.bookstore.back.controller.dto.BookResponse;
import es.cesguiro.bookstore.back.controller.dto.Response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class BookConsole {

    static void main() {
        Menu menu = new Menu();
        BeanContainer container = AppConfig.createContainer();
        BookController bookController = container.get(BookController.class);
        String option;

        do {
            menu.show();
            option = IO.readln("Opción: ").trim();

            switch (option) {
                case "1" -> listBooks(bookController);
                case "2" -> findBook(bookController);
                case "3" -> createBook(bookController);
                case "0" -> IO.println("Hasta pronto");
                default -> IO.println("Opción no válida");
            }
        } while (!option.equals("0"));
    }

    private static void listBooks(BookController bookController) {
        Response<List<BookResponse>> response = bookController.findAll();
        IO.println(response.getMessage());
        for (BookResponse book : response.getData()) {
            IO.println(book.isbn() + " - " + book.title() + " (" + book.price() + " €)");
        }
    }

    private static void findBook(BookController bookController) {
        String isbn = IO.readln("ISBN: ").trim();
        Response<BookResponse> response = bookController.findByIsbn(isbn);
        IO.println(response.getMessage());
        if (response.isSuccess()) {
            showBook(response.getData());
        }
    }

    private static void createBook(BookController bookController) {
        BookCreateRequest request;
        try {
            request = readBook();
        } catch (NumberFormatException | DateTimeParseException e) {
            IO.println("Dato no válido: revisa los números y la fecha");
            return;
        }
        Response<BookResponse> response = bookController.create(request);
        IO.println(response.getMessage());
        if (response.isSuccess()) {
            showBook(response.getData());
        }
    }

    private static BookCreateRequest readBook() {
        String isbn = IO.readln("ISBN: ").trim();
        String title = IO.readln("Título: ").trim();
        String synopsis = IO.readln("Sinopsis: ").trim();
        String pageCount = IO.readln("Páginas: ").trim();
        String publicationDate = IO.readln("Fecha de publicación (aaaa-mm-dd): ").trim();
        String basePrice = IO.readln("Precio base: ").trim();
        String discount = IO.readln("Descuento (%): ").trim();
        String publisherId = IO.readln("Id de la editorial: ").trim();
        String authorIds = IO.readln("Ids de los autores, separados por comas: ").trim();

        return new BookCreateRequest(
                isbn,
                title,
                synopsis,
                pageCount.isEmpty() ? 0 : Integer.parseInt(pageCount),
                publicationDate.isEmpty() ? null : LocalDate.parse(publicationDate),
                basePrice.isEmpty() ? null : new BigDecimal(basePrice),
                discount.isEmpty() ? 0 : Integer.parseInt(discount),
                publisherId.isEmpty() ? null : Long.valueOf(publisherId),
                Arrays.stream(authorIds.split(","))
                        .map(String::trim)
                        .filter(id -> !id.isEmpty())
                        .map(Long::valueOf)
                        .toList());
    }

    private static void showBook(BookResponse book) {
        IO.println("Título: " + book.title());
        IO.println("ISBN: " + book.isbn());
        IO.println("Sinopsis: " + book.synopsis());
        IO.println("Páginas: " + book.pageCount());
        IO.println("Publicación: " + book.publicationDate());
        IO.println("Precio: " + book.price() + " €");
        IO.println("Editorial: " + book.publisher());
        IO.println("Autores:");
        for (String author : book.authors()) {
            IO.println("  - " + author);
        }
    }
}
