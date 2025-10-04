package com.projeto.vagasapp.controller;

import com.projeto.vagasapp.dto.AuthResponse;
import com.projeto.vagasapp.dto.LoginRequest;
import com.projeto.vagasapp.dto.RegisterRequest;
import com.projeto.vagasapp.model.User;
import com.projeto.vagasapp.repository.UserRepository;
import com.projeto.vagasapp.service.JwtService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // Endpoint de registro
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody @Valid RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            return ResponseEntity.badRequest().body(new AuthResponse("Erro: Email já cadastrado"));
        }

        if (userRepository.existsByUsername(request.username())) {
            return ResponseEntity.badRequest().body(new AuthResponse("Erro: Username já cadastrado"));
        }

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));

        userRepository.save(user);

        String token = jwtService.generateToken(user.getUsername());

        return ResponseEntity.ok(new AuthResponse(token));
    }

    // Endpoint de login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request) {
        var userOpt = userRepository.findByEmail(request.email());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body(new AuthResponse("Erro: Usuário não encontrado"));
        }

        User user = userOpt.get();
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            return ResponseEntity.status(401).body(new AuthResponse("Erro: Senha incorreta"));
        }

        String token = jwtService.generateToken(user.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
