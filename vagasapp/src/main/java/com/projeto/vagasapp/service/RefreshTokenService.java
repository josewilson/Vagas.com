package com.projeto.vagasapp.service;

import com.projeto.vagasapp.model.RefreshToken;
import com.projeto.vagasapp.model.User;
import com.projeto.vagasapp.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Value("${jwt.refresh-expiration-ms}")
    private Long refreshTokenDurationMs;

    private final RefreshTokenRepository repo;

    public RefreshTokenService(RefreshTokenRepository repo) {
        this.repo = repo;
    }

    public RefreshToken createRefreshToken(User user) {
        // remove existing
        repo.deleteByUser(user);
        RefreshToken token = new RefreshToken();
        token.setUser(user);
        token.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));
        token.setToken(UUID.randomUUID().toString());
        return repo.save(token);
    }

    public Optional<RefreshToken> findByToken(String token) {
        return repo.findByToken(token);
    }

    public boolean isTokenValid(String token) {
        return findByToken(token)
                .map(t -> t.getExpiryDate().isAfter(Instant.now()))
                .orElse(false);
    }

    public User getUserFromToken(String token) {
        return findByToken(token).map(RefreshToken::getUser).orElse(null);
    }

    public void deleteByUser(User user) {
        repo.deleteByUser(user);
    }
}
