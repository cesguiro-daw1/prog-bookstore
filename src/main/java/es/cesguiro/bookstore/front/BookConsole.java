package es.cesguiro.bookstore.front;

import es.cesguiro.bookstore.back.controller.BookController;
import es.cesguiro.bookstore.back.controller.dto.Response;
import es.cesguiro.bookstore.back.domain.model.Book;

import java.util.List;

public class BookConsole {

    static void main() {
        Menu menu = new Menu();
        BookController bookController = new BookController();
        String option;

        do {
            menu.show();
            option = IO.readln("Opción: ").trim();

            switch (option) {
                case "1" -> listBooks(bookController);
                case "2" -> IO.println("Has pedido buscar un libro por ISBN");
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
}
