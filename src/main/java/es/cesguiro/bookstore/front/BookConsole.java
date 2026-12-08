package es.cesguiro.bookstore.front;

public class BookConsole {

    static void main() {
        Menu menu = new Menu();
        String option;

        do {
            menu.show();
            option = IO.readln("Opción: ").trim();

            switch (option) {
                case "1" -> IO.println("Has pedido listar los libros");
                case "2" -> IO.println("Has pedido buscar un libro por ISBN");
                case "0" -> IO.println("Hasta pronto");
                default -> IO.println("Opción no válida");
            }
        } while (!option.equals("0"));
    }
}
