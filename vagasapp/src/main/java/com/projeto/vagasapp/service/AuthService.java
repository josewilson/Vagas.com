package com.projeto.vagasapp.service;

import com.projeto.vagasapp.dto.AuthResponse;
import com.projeto.vagasapp.dto.LoginRequest;
import com.projeto.vagasapp.dto.RegisterRequest;
import com.projeto.vagasapp.model.RefreshToken;
import com.projeto.vagasapp.model.Role;
import com.projeto.vagasapp.model.User;
import com.projeto.vagasapp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final RefreshTokenService refreshTokenService;

    public AuthService(UserRepository repo, PasswordEncoder encoder, JwtService jwt,
                       RefreshTokenService refreshTokenService) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
        this.refreshTokenService = refreshTokenService;
    }

    public AuthResponse register(RegisterRequest req) {
        if (repo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }
        User u = new User(req.getName(), req.getEmail(), encoder.encode(req.getPassword()), Role.ROLE_USER);
        repo.save(u);
        String accessToken = jwt.generateToken( u.getEmail() );
        RefreshToken rt = refreshTokenService.createRefreshToken(u);
        return new AuthResponse(accessToken, rt.getToken());
    }

    public AuthResponse login(LoginRequest req) {
        User u = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Credenciais inválidas."));
        if (!encoder.matches(req.getPassword(), u.getPassword())) {
            throw new IllegalArgumentException("Credenciais inválidas.");
        }
        String accessToken = jwt.generateToken(u.getEmail());
        RefreshToken rt = refreshTokenService.createRefreshToken(u);
        return new AuthResponse(accessToken, rt.getToken());
    }

    // utilitário usado pelo refresh controller
    public String generateTokenForUser(User u) {
        return jwt.generateToken(u.getEmail());
    }
}
