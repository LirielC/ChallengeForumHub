# 🎓 Forum Hub - API REST

API REST para gerenciamento de fórum de discussões, desenvolvida como parte do desafio Alura.

## 📋 Sobre o Projeto

Forum Hub é uma API REST que permite usuários criarem e gerenciarem tópicos de discussão sobre cursos. A aplicação implementa autenticação JWT, controle de acesso e todas as operações CRUD necessárias.

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.2**
- **Spring Security** (Autenticação JWT)
- **Spring Data JPA** (Persistência)
- **MySQL** (Banco de dados)
- **Maven** (Gerenciamento de dependências)
- **Lombok** (Redução de boilerplate)
- **SpringDoc OpenAPI** (Documentação Swagger)
- **Bean Validation** (Validação de dados)

## 📦 Funcionalidades

### Autenticação
- ✅ Cadastro de novos usuários
- ✅ Login com geração de token JWT
- ✅ Senhas criptografadas com BCrypt

### Tópicos
- ✅ Criar novo tópico (requer autenticação)
- ✅ Listar todos os tópicos (com paginação)
- ✅ Buscar tópico específico por ID
- ✅ Atualizar tópico (apenas o autor)
- ✅ Deletar tópico (apenas o autor)

### Segurança
- ✅ Autenticação via JWT Bearer Token
- ✅ Controle de acesso por autor
- ✅ Validação de dados de entrada
- ✅ Tratamento global de exceções

## 🔧 Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

- **JDK 17** ou superior
- **Maven 3.6+**
- **MySQL 8.0+**

## ⚙️ Configuração

### 1. Configurar Banco de Dados

Crie um banco de dados MySQL:

```sql
CREATE DATABASE forumhub;
```

### 2. Configurar Variáveis de Ambiente (Opcional)

Você pode configurar as seguintes variáveis de ambiente ou editar o arquivo `application.properties`:

```properties
# Banco de Dados
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=root
spring.datasource.password=root

# JWT
jwt.secret=sua-chave-secreta-aqui
jwt.expiration=86400000
```

### 3. Instalar Dependências

```bash
mvn clean install
```

## 🏃 Como Executar

### Opção 1: Via Maven

```bash
mvn spring-boot:run
```

### Opção 2: Via JAR

```bash
mvn clean package
java -jar target/forumhub-1.0.0.jar
```

A aplicação estará disponível em: `http://localhost:8080`

## 📚 Documentação da API

Após iniciar a aplicação, acesse a documentação interativa Swagger:

**URL:** `http://localhost:8080/swagger-ui.html`

## 🔐 Endpoints

### Autenticação

#### Cadastrar Usuário
```http
POST /auth/cadastro
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao@email.com",
  "senha": "senha123"
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao@email.com"
}
```

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "email": "joao@email.com",
  "senha": "senha123"
}
```

**Resposta (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tipo": "Bearer"
}
```

### Tópicos

#### Criar Tópico
```http
POST /topicos
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como configurar autenticação JWT?",
  "cursoId": 1
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como configurar autenticação JWT?",
  "dataCriacao": "2026-02-20T10:30:00",
  "status": "ABERTO",
  "nomeAutor": "João Silva",
  "emailAutor": "joao@email.com",
  "nomeCurso": "Spring Boot"
}
```

#### Listar Todos os Tópicos
```http
GET /topicos?page=0&size=10&sort=dataCriacao,desc
```

**Resposta (200 OK):**
```json
{
  "content": [
    {
      "id": 1,
      "titulo": "Dúvida sobre Spring Security",
      "mensagem": "Como configurar autenticação JWT?",
      "dataCriacao": "2026-02-20T10:30:00",
      "status": "ABERTO",
      "nomeAutor": "João Silva",
      "emailAutor": "joao@email.com",
      "nomeCurso": "Spring Boot"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10
  },
  "totalElements": 1,
  "totalPages": 1
}
```

#### Buscar Tópico por ID
```http
GET /topicos/{id}
```

#### Atualizar Tópico
```http
PUT /topicos/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Dúvida sobre Spring Security - RESOLVIDO",
  "mensagem": "Como configurar autenticação JWT? Consegui resolver!"
}
```

#### Deletar Tópico
```http
DELETE /topicos/{id}
Authorization: Bearer {token}
```

**Resposta (204 No Content)**

## 🔒 Autenticação

A API utiliza autenticação JWT (JSON Web Token). Para acessar endpoints protegidos:

1. Faça login via `/auth/login`
2. Copie o token retornado
3. Adicione o header em todas as requisições protegidas:
   ```
   Authorization: Bearer {seu-token-aqui}
   ```

## 📊 Códigos de Status HTTP

| Código | Descrição |
|--------|-----------|
| 200 | OK - Requisição bem-sucedida |
| 201 | Created - Recurso criado com sucesso |
| 204 | No Content - Recurso deletado com sucesso |
| 400 | Bad Request - Dados inválidos |
| 401 | Unauthorized - Não autenticado |
| 403 | Forbidden - Sem permissão |
| 404 | Not Found - Recurso não encontrado |
| 500 | Internal Server Error - Erro no servidor |

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas:

```
src/main/java/com/alura/forumhub/
├── config/              # Configurações (Security, OpenAPI)
├── controller/          # Controllers REST
├── domain/              # Entidades do domínio
│   ├── usuario/
│   ├── topico/
│   └── curso/
├── dto/                 # Data Transfer Objects
│   ├── usuario/
│   ├── topico/
│   ├── curso/
│   └── autenticacao/
├── exception/           # Exceções personalizadas e handlers
├── repository/          # Repositories JPA
├── security/            # Filtros e serviços de segurança
└── service/             # Regras de negócio
```

## 🎯 Regras de Negócio

1. ✅ Apenas usuários autenticados podem criar tópicos
2. ✅ Apenas o autor pode editar ou deletar seu próprio tópico
3. ✅ A data de criação é gerada automaticamente pelo sistema
4. ✅ Todo tópico deve estar vinculado a um curso existente
5. ✅ Não é permitido duplicação de título + mensagem

## 🗄️ Modelo de Dados

### Tabela: usuarios
- `id` (PK)
- `nome`
- `email` (UNIQUE)
- `senha` (hash BCrypt)
- `ativo`

### Tabela: cursos
- `id` (PK)
- `nome` (UNIQUE)
- `categoria`

### Tabela: topicos
- `id` (PK)
- `titulo`
- `mensagem`
- `data_criacao`
- `status`
- `autor_id` (FK → usuarios)
- `curso_id` (FK → cursos)

## 🧪 Testando a API

### 1. Cadastrar um usuário
```bash
curl -X POST http://localhost:8080/auth/cadastro \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Silva",
    "email": "maria@email.com",
    "senha": "senha123"
  }'
```

### 2. Fazer login
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "maria@email.com",
    "senha": "senha123"
  }'
```

### 3. Criar um tópico (com token)
```bash
curl -X POST http://localhost:8080/topicos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {seu-token}" \
  -d '{
    "titulo": "Dúvida sobre JPA",
    "mensagem": "Como fazer relacionamento Many-to-One?",
    "cursoId": 1
  }'
```

### 4. Listar tópicos
```bash
curl -X GET http://localhost:8080/topicos
```

## 📝 Dados Iniciais (Opcional)

Para facilitar os testes, você pode criar alguns cursos diretamente no banco:

```sql
INSERT INTO cursos (nome, categoria) VALUES 
('Spring Boot', 'BACK_END'),
('React', 'FRONT_END'),
('Java Avançado', 'PROGRAMACAO'),
('DevOps com Docker', 'DEVOPS');
```

## 🛠️ Desenvolvimento

### Estrutura de Pacotes

- **config**: Configurações do Spring (Security, OpenAPI)
- **controller**: Camada de apresentação (REST Controllers)
- **domain**: Entidades JPA e enums
- **dto**: Objetos de transferência de dados
- **exception**: Exceções personalizadas e tratamento global
- **repository**: Interfaces JPA Repository
- **security**: Filtros e serviços de segurança JWT
- **service**: Camada de negócio

### Boas Práticas Implementadas

✅ Arquitetura em camadas (Controller → Service → Repository)  
✅ Separação de responsabilidades  
✅ DTOs para entrada e saída de dados  
✅ Validação de dados com Bean Validation  
✅ Tratamento global de exceções  
✅ Uso de Records do Java para DTOs  
✅ Transações com `@Transactional`  
✅ Paginação de resultados  
✅ Documentação com Swagger/OpenAPI  
✅ Senhas criptografadas com BCrypt  
✅ Autenticação stateless com JWT  

## 🔍 Troubleshooting

### Erro de conexão com MySQL
- Verifique se o MySQL está rodando
- Confirme as credenciais em `application.properties`
- Certifique-se de que o banco `forumhub` foi criado

### Erro 401 Unauthorized
- Verifique se o token JWT está sendo enviado no header
- Confirme se o token não expirou (válido por 24h)
- Certifique-se de usar o formato: `Bearer {token}`

### Erro 403 Forbidden
- Você está tentando editar/deletar um tópico de outro usuário
- Apenas o autor pode modificar seus próprios tópicos

## 📄 Licença

Este projeto foi desenvolvido como parte do desafio da Alura.

## 👨‍💻 Autor

Desenvolvido para o desafio Forum Hub - Alura

---

**Documentação Swagger:** http://localhost:8080/swagger-ui.html  
**API Docs JSON:** http://localhost:8080/v3/api-docs
