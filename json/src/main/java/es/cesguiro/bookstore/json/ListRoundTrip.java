package es.cesguiro.bookstore.json;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

public class ListRoundTrip {

    public static void main(String[] args) {
        JsonMapper mapper = new JsonMapper();

        List<BookSummaryResponse> original = List.of(
                new BookSummaryResponse("9780134685991", "Effective Java", List.of("Joshua Bloch")),
                new BookSummaryResponse("9780321349606", "Java Concurrency in Practice", List.of("Brian Goetz")),
                new BookSummaryResponse("9780132350884", "Clean Code", List.of("Robert C. Martin")));

        String json = mapper.writeValueAsString(original);
        IO.println(json);

        List<BookSummaryResponse> recovered =
                mapper.readValue(json, new TypeReference<List<BookSummaryResponse>>() {});
        IO.println("Iguales: " + original.equals(recovered));

        // Sin TypeReference, Jackson no sabe qué hay dentro de la lista: crea mapas
        List<?> untyped = mapper.readValue(json, List.class);
        IO.println("Sin TypeReference: " + untyped.getFirst().getClass().getName());
    }
}
