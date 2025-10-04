package com.projeto.vagasapp.controller;

import com.projeto.vagasapp.dto.RefreshTokenRequest;
import com.projeto.vagasapp.dto.RefreshTokenResponse;
import com.projeto.vagasapp.model.User;
import com.projeto.vagasapp.service.AuthService;
import com.projeto.vagasapp.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class RefreshTokenController {

    private final RefreshTokenService refreshService;
    private final AuthService authService;

    public RefreshTokenController(RefreshTokenService refreshService, AuthService authService) {
        this.refreshService = refreshService;
        this.authService = authService;
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {
        String token = request.getRefreshToken();
        if (!refreshService.isTokenValid(token)) {
            return ResponseEntity.badRequest().body("Refresh token inválido ou expirado.");
        }
        User user = refreshService.getUserFromToken(token);
        if (user == null) return ResponseEntity.badRequest().body("Usuário não encontrado.");
        String accessToken = authService.generateTokenForUser(user);
        return ResponseEntity.ok(new RefreshTokenResponse(accessToken, token));
    }
}
