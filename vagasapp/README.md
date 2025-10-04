📌 README - Vagas App (Módulo de Autenticação e Segurança)
🚀 Sobre o Projeto

O Vagas App é uma aplicação backend desenvolvida em Spring Boot 3, contendo um módulo de autenticação baseado em Spring Security + JWT, com suporte a H2 (dev/testes) e PostgreSQL (produção).

Este módulo será responsável por:

Cadastro de usuários (/api/auth/register);

Autenticação com login e geração de JWT (/api/auth/login);

Proteção de rotas privadas com Spring Security.

📂 Estrutura do Projeto
vagas-app/
 ├── pom.xml
 ├── README.md
 └── src/
     └── main/
         ├── java/com/projeto/vagasapp/
         │   ├── VagasAppApplication.java
         │   │
         │   ├── config/
         │   │   ├── SecurityConfig.java
         │   │   ├── JwtAuthenticationFilter.java
         │   │   └── JwtService.java
         │   │
         │   ├── controller/
         │   │   └── AuthController.java
         │   │
         │   ├── dto/
         │   │   ├── LoginRequest.java
         │   │   ├── RegisterRequest.java
         │   │   └── AuthResponse.java
         │   │
         │   ├── model/
         │   │   ├── User.java
         │   │   └── Role.java
         │   │
         │   ├── repository/
         │   │   └── UserRepository.java
         │   │
         │   └── service/
         │       ├── UserDetailsServiceImpl.java
         │       └── AuthService.java
         │
         └── resources/
             ├── application.properties
             └── application-dev.properties

⚙️ Tecnologias Utilizadas

Java 17

Spring Boot 3.3.3

Spring Security

JWT (jjwt)

Spring Data JPA

H2 Database (ambiente de desenvolvimento/teste)

PostgreSQL (produção)

Maven

📌 Configuração do Banco de Dados
🔹 application.properties
spring.application.name=vagas-app

# Profile ativo (dev ou prod)
spring.profiles.active=dev

# Configuração do JWT
jwt.secret=meuSegredoSuperSecretoParaJWT123456789
jwt.expiration=3600000

🔹 application-dev.properties (H2)
spring.datasource.url=jdbc:h2:mem:vagasdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.h2.console.enabled=true

🔹 application-prod.properties (PostgreSQL)
spring.datasource.url=jdbc:postgresql://localhost:5432/vagasdb
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

▶️ Como Rodar o Projeto
1. Criar o projeto via Spring Initializr

Ou clonar esse projeto pronto.

2. Compilar
mvn clean install

3. Rodar em DEV (H2)
mvn spring-boot:run -Dspring-boot.run.profiles=dev


Acesse o console do H2:
👉 http://localhost:8080/h2-console

4. Rodar em Produção (PostgreSQL)
mvn spring-boot:run -Dspring-boot.run.profiles=prod

🔑 Endpoints Disponíveis
1. Registrar Usuário

POST /api/auth/register

{
  "username": "wilson",
  "password": "123456",
  "role": "USER"
}

2. Login

POST /api/auth/login

{
  "username": "wilson",
  "password": "123456"
}


➡️ Retorno:

{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}

3. Acesso a Rotas Protegidas

Enviar o token no header:

Authorization: Bearer <TOKEN>

✅ Testando no Postman

Registrar usuário em /api/auth/register

Fazer login em /api/auth/login e copiar o token

Testar rota protegida enviando Authorization: Bearer <TOKEN>

🛠️ Comandos Úteis

Compilar: mvn clean install

Rodar com H2 (default): mvn spring-boot:run

Rodar com PostgreSQL:
mvn spring-boot:run -Dspring-boot.run.profiles=prod