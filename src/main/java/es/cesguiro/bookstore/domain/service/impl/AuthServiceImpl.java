package es.cesguiro.bookstore.domain.service.impl;

import es.cesguiro.bookstore.domain.dto.TokenPair;
import es.cesguiro.bookstore.domain.exception.InvalidCredentialsException;
import es.cesguiro.bookstore.domain.exception.InvalidTokenException;
import es.cesguiro.bookstore.domain.model.AuthToken;
import es.cesguiro.bookstore.domain.model.AuthenticatedUser;
import es.cesguiro.bookstore.domain.model.TokenType;
import es.cesguiro.bookstore.domain.model.User;
import es.cesguiro.bookstore.domain.repository.TokenRepository;
import es.cesguiro.bookstore.domain.repository.UserRepository;
import es.cesguiro.bookstore.domain.security.Tokens;
import es.cesguiro.bookstore.domain.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final Clock clock;
    private final Duration accessTtl;
    private final Duration refreshTtl;
    private final String dummyHash;

    public AuthServiceImpl(UserRepository userRepository,
                           TokenRepository tokenRepository,
                           PasswordEncoder passwordEncoder,
                           Clock clock,
                           @Value("${app.auth.access-ttl}") Duration accessTtl,
                           @Value("${app.auth.refresh-ttl}") Duration refreshTtl) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.clock = clock;
        this.accessTtl = accessTtl;
        this.refreshTtl = refreshTtl;
        this.dummyHash = passwordEncoder.encode("dummy");
    }

    @Override
    public TokenPair login(String username, String password) {
        if (username == null || password == null) {
            throw new InvalidCredentialsException();
        }
        // Mismo error si no existe el usuario o si falla la contraseña, y en el mismo tiempo:
        // si no existe, se compara igualmente con un hash de relleno
        Optional<User> found = userRepository.findByUsername(username);
        boolean matches = passwordEncoder.matches(password,
                found.map(User::passwordHash).orElse(dummyHash));
        User user = found.filter(u -> matches)
                .orElseThrow(InvalidCredentialsException::new);

        // Cada login abre una familia de tokens nueva
        return issueTokens(user.id(), UUID.randomUUID().toString());
    }

    // synchronized: dos renovaciones a la vez no pueden consumir el mismo token
    @Override
    public synchronized TokenPair refresh(String refreshToken) {
        AuthToken token = findRefreshToken(refreshToken);

        if (token.consumed()) {
            log.warn("Refresh token reused by user {}: session revoked", token.userId());
            tokenRepository.deleteByFamily(token.familyId());
            throw new InvalidTokenException();
        }

        tokenRepository.save(token.consume());
        return issueTokens(token.userId(), token.familyId());
    }

    @Override
    public synchronized void logout(String refreshToken) {
        tokenRepository.deleteByFamily(findRefreshToken(refreshToken).familyId());
    }

    @Override
    public Optional<AuthenticatedUser> authenticate(String accessToken) {
        return tokenRepository.findByHash(Tokens.hash(accessToken))
                .filter(token -> token.type() == TokenType.ACCESS && !isExpired(token))
                .flatMap(token -> userRepository.findById(token.userId()))
                .map(user -> new AuthenticatedUser(user.id(), user.role()));
    }

    private AuthToken findRefreshToken(String refreshToken) {
        if (refreshToken == null) {
            throw new InvalidTokenException();
        }
        return tokenRepository.findByHash(Tokens.hash(refreshToken))
                .filter(token -> token.type() == TokenType.REFRESH && !isExpired(token))
                .orElseThrow(InvalidTokenException::new);
    }

    private TokenPair issueTokens(long userId, String familyId) {
        String accessToken = Tokens.generate();
        String refreshToken = Tokens.generate();
        save(accessToken, TokenType.ACCESS, familyId, userId, accessTtl);
        save(refreshToken, TokenType.REFRESH, familyId, userId, refreshTtl);
        return new TokenPair(accessToken, refreshToken);
    }

    private void save(String value, TokenType type, String familyId, long userId, Duration ttl) {
        Instant expiresAt = Instant.now(clock).plus(ttl);
        tokenRepository.save(
                new AuthToken(Tokens.hash(value), type, familyId, userId, expiresAt, false));
    }

    private boolean isExpired(AuthToken token) {
        return !Instant.now(clock).isBefore(token.expiresAt());
    }
}
