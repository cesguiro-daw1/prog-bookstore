package es.cesguiro.bookstore.json;

import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

public class FirstJson {

    public static void main(String[] args) {
        JsonMapper mapper = new JsonMapper().rebuild()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .build();

        BookSummaryResponse book = new BookSummaryResponse(
                "9780134685991", "Effective Java", List.of("Joshua Bloch"));

        IO.println(mapper.writeValueAsString(book));
    }
}
