package es.cesguiro.bookstore.json;

import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.exc.UnrecognizedPropertyException;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DatesAndNames {

    public static void main(String[] args) {
        JsonMapper mapper = new JsonMapper();

        BookResponse book = new BookResponse("9780134685991", "Effective Java",
                "Buenas prácticas para programar en Java", 412, LocalDate.of(2018, 1, 6),
                new BigDecimal("36.00"), "Addison-Wesley", List.of("Joshua Bloch"));
        IO.println(mapper.writeValueAsString(book));

        String json = """
                {"isbn": "9780134685991", "title": "Effective Java", "format": "ebook"}
                """;
        // En BookResponse, page_count es un int: si falta, la lectura falla. Se usa el resumen
        IO.println("Por defecto: " + mapper.readValue(json, BookSummaryResponse.class));

        JsonMapper strict = mapper.rebuild()
                .enable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .build();
        try {
            strict.readValue(json, BookSummaryResponse.class);
        } catch (UnrecognizedPropertyException e) {
            IO.println("Estricto: propiedad desconocida '" + e.getPropertyName() + "'");
        }
    }
}
