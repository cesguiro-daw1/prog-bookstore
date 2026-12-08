package es.cesguiro.bookstore.front;

import es.cesguiro.bookstore.back.controller.BookController;
import es.cesguiro.bookstore.back.controller.dto.Response;
import es.cesguiro.bookstore.back.domain.model.Author;
import es.cesguiro.bookstore.back.domain.model.Book;
import es.cesguiro.bookstore.back.domain.service.BookService;
import es.cesguiro.bookstore.back.domain.service.impl.BookServiceImpl;
import es.cesguiro.bookstore.back.persistence.dao.BookDao;
import es.cesguiro.bookstore.back.persistence.dao.impl.BookDaoImpl;
import es.cesguiro.bookstore.back.persistence.repository.BookRepository;
import es.cesguiro.bookstore.back.persistence.repository.impl.BookRepositoryImpl;

import java.util.List;

public class BookConsole {

    static void main() {
        Menu menu = new Menu();
        BookDao bookDao = new BookDaoImpl();
        BookRepository bookRepository = new BookRepositoryImpl(bookDao);
        BookService bookService = new BookServiceImpl(bookRepository);
        BookController bookController = new BookController(bookService);
        String option;

        do {
            menu.show();
            option = IO.readln("Opción: ").trim();

            switch (option) {
                case "1" -> listBooks(bookController);
                case "2" -> findBook(bookController);
                case "0" -> IO.println("Hasta pronto");
                default -> IO.println("Opción no válida");
            }
        } while (!option.equals("0"));
    }

    private static void listBooks(BookController bookController) {
        Response<List<Book>> response = bookController.findAll();
        IO.println(response.getMessage());
        for (Book book : response.getData()) {
            IO.println(book);
        }
    }

    private static void findBook(BookController bookController) {
        String isbn = IO.readln("ISBN: ").trim();
        Response<Book> response = bookController.findByIsbn(isbn);
        IO.println(response.getMessage());
        if (response.isSuccess()) {
            showBook(response.getData());
        }
    }

    private static void showBook(Book book) {
        IO.println("Título: " + book.getTitle());
        IO.println("ISBN: " + book.getIsbn());
        IO.println("Sinopsis: " + book.getSynopsis());
        IO.println("Páginas: " + book.getPageCount());
        IO.println("Publicación: " + book.getPublicationDate());
        IO.println("Precio base: " + book.getBasePrice() + " €");
        IO.println("Descuento: " + book.getDiscountPercentage() + " %");
        IO.println("Editorial: " + book.getPublisher().getName());
        IO.println("Autores:");
        for (Author author : book.getAuthors()) {
            IO.println("  - " + author.getName() + " (" + author.getNationality() + ")");
        }
    }
}
