# Cadastro de Usuários

API REST para cadastro de usuários, desenvolvida com Java 21 e Spring Boot 3.

## Tecnologias

- Java 21
- Spring Boot 3.4.3
- Maven

## Como executar

```bash
mvn spring-boot:run
```

A aplicação sobe na porta **8080**.

## Endpoints

### Listar todos os usuários

```
GET /usuarios
```

**Resposta 200:**
```json
[
  { "id": 1, "nome": "Ana Silva", "email": "ana@email.com" }
]
```

---

### Cadastrar usuário

```
POST /usuarios
Content-Type: application/json
```

**Body:**
```json
{
  "nome": "Ana Silva",
  "email": "ana@email.com"
}
```

**Resposta 201:**
```json
{ "id": 1, "nome": "Ana Silva", "email": "ana@email.com" }
```

---

### Deletar usuário

```
DELETE /usuarios/{id}
```

**Resposta 204** — usuário removido com sucesso.  
**Resposta 404** — usuário não encontrado.

---

## Validações

- `nome` é obrigatório
- `email` é obrigatório e deve ser válido

Erros de validação retornam **400 Bad Request**.
