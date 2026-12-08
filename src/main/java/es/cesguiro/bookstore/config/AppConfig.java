package es.cesguiro.bookstore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.time.Clock;

@Configuration
public class AppConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }

    @Bean
    public RestClient distributorRestClient(RestClient.Builder builder,
                                            @Value("${app.distributor.url}") String url) {
        return builder.baseUrl(url).build();
    }
}
