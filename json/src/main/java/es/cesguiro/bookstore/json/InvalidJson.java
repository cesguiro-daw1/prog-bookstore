package es.cesguiro.bookstore.json;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.dataformat.xml.XmlMapper;

import java.time.Instant;

public class InvalidJson {

    private static final JsonMapper MAPPER = new JsonMapper();

    public static void main(String[] args) {
        String valid = """
                {"isbn": "9780134685991", "title": "Effective Java", "synopsis": "...",
                 "pageCount": 412, "publicationDate": "2018-01-06", "basePrice": 40.00,
                 "discountPercentage": 10, "publisherId": 1, "authorIds": [1]}
                """;
        String unclosed = """
                {"isbn": "9780134685991", "title": "Effective Java"
                """;

        show("Correcto", valid);
        show("Llave sin cerrar", unclosed);
        show("Vacío", "");
    }

    // Devuelve null si el JSON se puede leer
    static ApiError parseOrError(String json) {
        try {
            MAPPER.readValue(json, BookCreateRequest.class);
            return null;
        } catch (JacksonException e) {
            return new ApiError(400, "El cuerpo de la petición no es un JSON válido", Instant.now());
        }
    }

    private static void show(String name, String json) {
        ApiError error = parseOrError(json);
        if (error == null) {
            IO.println(name + ": sin errores");
            return;
        }
        IO.println(name + ": " + MAPPER.writeValueAsString(error));
        // Opcional: la misma respuesta en XML
        IO.println(name + ": " + new XmlMapper().writeValueAsString(error));
    }
}
