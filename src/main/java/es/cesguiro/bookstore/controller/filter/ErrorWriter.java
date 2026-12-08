package es.cesguiro.bookstore.controller.filter;

import es.cesguiro.bookstore.controller.dto.ApiError;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.time.Clock;
import java.time.Instant;

@Component
public class ErrorWriter {

    private final JsonMapper jsonMapper;
    private final Clock clock;

    public ErrorWriter(JsonMapper jsonMapper, Clock clock) {
        this.jsonMapper = jsonMapper;
        this.clock = clock;
    }

    public void write(HttpServletResponse response, HttpStatus status, String message)
            throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        ApiError error = new ApiError(status.value(), message, Instant.now(clock));
        response.getOutputStream().write(jsonMapper.writeValueAsBytes(error));
    }
}
