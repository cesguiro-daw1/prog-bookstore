package es.cesguiro.bookstore.back.domain.model;

public class Author {

    private final long id;
    private final String name;
    private final String nationality;
    private final String biography;

    // Referencia a un autor por su id: el service carga el resto de datos
    public Author(long id) {
        this(id, null, null, null);
    }

    public Author(long id, String name, String nationality, String biography) {
        this.id = id;
        this.name = name;
        this.nationality = nationality;
        this.biography = biography;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public String getBiography() {
        return biography;
    }

    @Override
    public String toString() {
        return "Author{id=" + id + ", name='" + name + "', nationality='" + nationality
                + "', biography='" + biography + "'}";
    }
}
