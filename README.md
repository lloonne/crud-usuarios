# 👤 CRUD de Usuários — Spring Boot + SQLite

API REST completa para gerenciamento de usuários, construída com Java 17, Spring Boot 3 e SQLite.

## 🚀 Como rodar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Passos

```bash
# Clone o repositório
git clone https://github.com/lloonne/crud-usuarios.git
cd crud-usuarios

# Compile e rode
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## 📡 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/usuarios` | Lista todos os usuários |
| GET | `/api/usuarios/{id}` | Busca usuário por ID |
| POST | `/api/usuarios` | Cria um novo usuário |
| PUT | `/api/usuarios/{id}` | Atualiza um usuário |
| DELETE | `/api/usuarios/{id}` | Remove um usuário |

---

## 📋 Exemplos de uso

### Criar usuário
```http
POST /api/usuarios
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao@email.com",
  "senha": "minhasenha123"
}
```

### Atualizar usuário
```http
PUT /api/usuarios/1
Content-Type: application/json

{
  "nome": "João Atualizado",
  "email": "joao.novo@email.com",
  "senha": "novasenha456"
}
```

### Deletar usuário
```http
DELETE /api/usuarios/1
```

---

## 🏗️ Estrutura do projeto

```
src/
└── main/
    ├── java/com/example/crud/
    │   ├── CrudApplication.java       # Classe principal
    │   ├── controller/
    │   │   └── UsuarioController.java # Endpoints REST
    │   ├── model/
    │   │   └── Usuario.java           # Entidade JPA
    │   ├── repository/
    │   │   └── UsuarioRepository.java # Acesso ao banco
    │   └── service/
    │       └── UsuarioService.java    # Regras de negócio
    └── resources/
        └── application.properties    # Configurações
```

## 🛠️ Tecnologias

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- SQLite
- Lombok
- Maven

---

Feito por [João Marcelo](https://github.com/lloonne)
