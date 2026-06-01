# Dunnas Fintech Test API

API REST desenvolvida em **Java 8 + Spring Boot 2.7** para gerenciamento de usuários, contas digitais, depósitos, transferências internas e transações Pix.

O projeto foi construído seguindo boas práticas de arquitetura, segurança e observabilidade, utilizando JWT, PostgreSQL, Kafka, Docker e documentação OpenAPI.

---

# Tecnologias

- Java 8
- Spring Boot 2.7.18
- Spring Security
- JWT Authentication
- Spring Data JPA
- PostgreSQL
- Flyway
- Apache Kafka
- OpenFeign
- Spring Retry
- Spring Actuator
- OpenAPI / Swagger
- Docker
- Docker Compose
- Lombok

---

# Arquitetura

O projeto está organizado em módulos de domínio:

```text
user
account
transaction
pix
security
common
config
```

Cada módulo segue a estrutura:

```text
controller
service
repository
entity
dto
```

---

# Funcionalidades

## Usuários

- Criar usuário
- Buscar usuário por ID
- Buscar usuário por e-mail
- Listar usuários
- Remover usuário

## Contas

- Criar conta
- Buscar conta por ID
- Buscar contas de um usuário
- Realizar depósito

## Pix

- Registrar chave Pix
- Consultar conta por chave Pix

## Transações

### Transferência Interna

Transferência entre contas da própria fintech.

### Pix

Transferência utilizando chave Pix.

## Segurança

- Login com JWT
- Senhas criptografadas com BCrypt
- Endpoints protegidos
- Controle de autenticação via Bearer Token

## Mensageria

Eventos de transações publicados no Apache Kafka.

---

# Segurança

## Login

**Endpoint**

```http
POST /auth/login
```

**Request**

```json
{
  "email": "admin@fintech.com",
  "password": "123456"
}
```

**Response**

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

Utilizar o token nos endpoints protegidos:

```http
Authorization: Bearer TOKEN
```

---

# Endpoints

## Usuários

### Criar usuário

```http
POST /users
```

```json
{
  "name": "João Neto",
  "email": "joao@email.com",
  "password": "123456"
}
```

### Buscar usuário por ID

```http
GET /users/{id}
```

### Buscar usuário por e-mail

```http
GET /users/email/{email}
```

### Listar usuários

```http
GET /users
```

### Remover usuário

```http
DELETE /users/{id}
```

---

## Contas

### Criar conta

```http
POST /accounts
```

```json
{
  "userId": "uuid-do-usuario"
}
```

### Buscar conta por ID

```http
GET /accounts/{id}
```

### Buscar contas do usuário

```http
GET /accounts/user/{userId}
```

### Realizar depósito

```http
POST /accounts/{accountId}/deposit
```

```json
{
  "amount": 1000.00
}
```

---

## Pix

### Registrar chave Pix

```http
POST /pix/accounts/{accountId}/keys
```

```json
{
  "pixKeyType": "EMAIL",
  "pixKey": "joao@email.com"
}
```

Tipos disponíveis:

```text
CPF
EMAIL
PHONE
RANDOM
```

### Buscar por chave Pix

```http
GET /pix/keys/{pixKey}
```

---

## Transferência Interna

```http
POST /transactions/internal-transfer
```

```json
{
  "senderAccountId": "uuid",
  "receiverAccountId": "uuid",
  "amount": 100.00
}
```

---

## Transferência Pix

```http
POST /transactions/pix
```

```json
{
  "senderPixKey": "origem@email.com",
  "receiverPixKey": "destino@email.com",
  "amount": 50.00
}
```

---

# Swagger

A documentação da API pode ser acessada em:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# Banco de Dados

PostgreSQL 15.

Configuração padrão:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://postgres:5432/fintech
    username: admin
    password: admin
```

---

# Kafka

Broker configurado via Docker Compose.

```yaml
spring:
  kafka:
    bootstrap-servers: kafka:9092
```

Exemplo de tópico:

```text
transaction-created
```

---

# Executando com Docker

## Build da aplicação

```bash
mvn clean package -DskipTests
```

## Subir containers

```bash
docker compose up --build -d
```

## Verificar containers

```bash
docker ps
```

Containers esperados:

```text
fintech-postgres
fintech-zookeeper
fintech-kafka
fintech-app
```

---

# Health Check

```http
GET /actuator/health
```

---

# Diferenciais Técnicos

- Arquitetura em camadas
- JWT Authentication
- BCrypt Password Encoder
- OpenAPI/Swagger
- Kafka Event Driven
- Flyway Migrations
- Docker Compose
- Spring Retry
- Feign Client
- PostgreSQL
- Java 8
- Boas práticas REST

---

# Autor

João Ferreira

Desafio técnico para vaga de Desenvolvedor Backend Java.