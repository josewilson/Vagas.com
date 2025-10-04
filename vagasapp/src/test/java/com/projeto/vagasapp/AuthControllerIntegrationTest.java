package com.projeto.vagasapp;

import com.projeto.vagasapp.dto.LoginRequest;
import com.projeto.vagasapp.dto.RegisterRequest;
import com.projeto.vagasapp.models.User;
import com.projeto.vagasapp.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Transactional // garante que cada teste rode em transação e faça rollback
class AuthControllerIntegrationTest {

    @Autowired
    private WebTestClient webTestClient;

    @Autowired
    private UserRepository userRepository;

    @Test
    void registerAndLogin() {
        // 1. Criar DTO de registro
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setUsername("wilson");
        registerRequest.setEmail("wilson@test.com");
        registerRequest.setPassword("123456");

        // 2. Registrar novo usuário
        webTestClient.post()
                .uri("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(registerRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.message").isEqualTo("Usuário registrado com sucesso!");

        // 3. Criar DTO de login
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("wilson@test.com");
        loginRequest.setPassword("123456");

        // 4. Fazer login
        webTestClient.post()
                .uri("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(loginRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.token").isNotEmpty();
    }

    @Test
    void shouldNotAllowDuplicateEmail() {
        // Criar usuário manualmente no banco
        User user = new User();
        user.setUsername("duplicado");
        user.setEmail("duplicado@test.com");
        user.setPassword("123456");
        userRepository.save(user);

        // Tentar registrar outro com mesmo e-mail
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setUsername("novo");
        registerRequest.setEmail("duplicado@test.com");
        registerRequest.setPassword("123456");

        webTestClient.post()
                .uri("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(registerRequest)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.error").isEqualTo("E-mail já cadastrado");
    }
}
