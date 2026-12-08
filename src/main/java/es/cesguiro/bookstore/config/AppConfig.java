package es.cesguiro.bookstore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestClient;

import java.time.Clock;

@Configuration
public class AppConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }

    // De spring-security-crypto: tampoco se puede anotar
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public RestClient distributorRestClient(RestClient.Builder builder,
                                            @Value("${app.distributor.url}") String url,
                                            @Value("${app.distributor.api-key}") String apiKey) {
        return builder.baseUrl(url)
                .defaultHeader("X-API-Key", apiKey)   // en todas las peticiones
                .build();
    }
}
