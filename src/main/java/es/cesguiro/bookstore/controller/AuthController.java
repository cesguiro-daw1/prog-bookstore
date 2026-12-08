package es.cesguiro.bookstore.controller;

import es.cesguiro.bookstore.controller.dto.LoginRequest;
import es.cesguiro.bookstore.controller.dto.RefreshRequest;
import es.cesguiro.bookstore.controller.dto.TokenResponse;
import es.cesguiro.bookstore.controller.mapper.AuthMapper;
import es.cesguiro.bookstore.domain.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody LoginRequest request) {
        return AuthMapper.toResponse(authService.login(request.username(), request.password()));
    }

    @PostMapping("/refresh")
    public TokenResponse refresh(@RequestBody RefreshRequest request) {
        return AuthMapper.toResponse(authService.refresh(request.refreshToken()));
    }

    // 204
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody RefreshRequest request) {
        authService.logout(request.refreshToken());
        return ResponseEntity.noContent().build();
    }
}
