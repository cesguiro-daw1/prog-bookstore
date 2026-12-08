package es.cesguiro.bookstore.front;

public class Menu {

    public void show() {
        IO.println("""

                1.- Listar libros
                2.- Buscar libro por ISBN
                3.- Crear libro
                0.- Salir
                ----------------------""");
    }
}
