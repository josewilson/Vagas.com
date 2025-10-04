package com.projeto.vagasapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users") // tabela no banco
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username não pode ser vazio")
    @Column(nullable = false, unique = true)
    private String username;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email não pode ser vazio")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Senha não pode ser vazia")
    @Column(nullable = false)
    private String password;

    // Construtor padrão necessário para JPA
    public User() {}

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
