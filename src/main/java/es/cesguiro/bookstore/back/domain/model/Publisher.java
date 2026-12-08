package es.cesguiro.bookstore.back.domain.model;

public class Publisher {

    private final long id;
    private final String name;

    // Referencia a una editorial por su id: el service carga el resto de datos
    public Publisher(long id) {
        this(id, null);
    }

    public Publisher(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Publisher{id=" + id + ", name='" + name + "'}";
    }
}
