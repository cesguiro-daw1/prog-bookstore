package es.cesguiro.bookstore;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Claves ficticias: las pruebas no dependen del .env
@SpringBootTest(properties = {"app.api-key=test-key", "app.distributor.api-key=test-key"})
class BookstoreApplicationTests {

    @Test
    void contextLoads() {
    }
}
