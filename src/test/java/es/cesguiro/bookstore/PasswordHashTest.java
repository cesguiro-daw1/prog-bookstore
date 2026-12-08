package es.cesguiro.bookstore;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordHashTest {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Test
    void samePasswordGivesDifferentHashes() {
        String first = passwordEncoder.encode("admin1234");
        String second = passwordEncoder.encode("admin1234");

        assertNotEquals(first, second);
        assertTrue(passwordEncoder.matches("admin1234", first));
        assertTrue(passwordEncoder.matches("admin1234", second));
    }
}
