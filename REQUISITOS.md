# 📋 Levantamento de Requisitos – Fórum Hub

## 📌 Requisitos Funcionais (RF)

### RF01 – Cadastro de Usuário ✅
- O sistema deve permitir o cadastro de novas pessoas usuárias
- Deve armazenar: nome, email, senha (criptografada)

**Implementação:**
- Endpoint: `POST /auth/cadastro`
- Validação de email único
- Senha criptografada com BCrypt

### RF02 – Autenticação ✅
- O sistema deve permitir login via email e senha
- Deve gerar um token JWT (Bearer) após autenticação bem-sucedida
- O token deve ser obrigatório para operações protegidas

**Implementação:**
- Endpoint: `POST /auth/login`
- Token JWT com validade de 24h
- Filtro de segurança para validação do token

### RF03 – Criar Tópico ✅
- Apenas pessoas usuárias autenticadas podem criar tópicos
- O tópico deve conter: Título, Mensagem, Curso
- A data de criação deve ser gerada automaticamente pelo sistema
- O tópico deve estar associado à pessoa autora autenticada

**Implementação:**
- Endpoint: `POST /topicos`
- Requer autenticação JWT
- Data de criação gerada com `@PrePersist`

### RF04 – Listar Tópicos ✅
- O sistema deve permitir listar todos os tópicos
- Deve permitir listar um tópico específico por ID

**Implementação:**
- Endpoint: `GET /topicos` (com paginação)
- Endpoint: `GET /topicos/{id}`

### RF05 – Atualizar Tópico ✅
- Apenas a pessoa autora pode atualizar seu próprio tópico
- Deve ser possível alterar: Título, Mensagem

**Implementação:**
- Endpoint: `PUT /topicos/{id}`
- Validação de autoria no service

### RF06 – Deletar Tópico ✅
- Apenas a pessoa autora pode deletar seu próprio tópico
- A operação deve exigir autenticação via token

**Implementação:**
- Endpoint: `DELETE /topicos/{id}`
- Validação de autoria no service

### RF07 – Controle de Acesso ✅
- O sistema deve impedir:
  - Criação de tópico sem autenticação
  - Atualização de tópico por outra pessoa usuária
  - Exclusão de tópico por outra pessoa usuária

**Implementação:**
- Spring Security com filtro JWT
- Validação de autoria nos métodos de service

### RF08 – Validação de Dados ✅
- O sistema deve validar:
  - Título obrigatório
  - Mensagem obrigatória
  - Curso obrigatório
  - Não permitir campos vazios

**Implementação:**
- Bean Validation com anotações `@NotBlank`, `@NotNull`
- Tratamento de `MethodArgumentNotValidException`

## 📌 Requisitos Não Funcionais (RNF)

### RNF01 – Segurança ✅
- Senhas devem ser armazenadas com hash (BCrypt)
- Autenticação via JWT
- Endpoints protegidos devem exigir token Bearer
- Retornar HTTP 401 (não autenticado) e 403 (não autorizado) quando necessário

**Implementação:**
- BCryptPasswordEncoder
- JWT com biblioteca jjwt
- SecurityFilter personalizado
- GlobalExceptionHandler para códigos HTTP

### RNF02 – Padrão REST ✅
- API deve seguir padrão REST
- Utilizar métodos HTTP adequados: GET, POST, PUT, DELETE

**Implementação:**
- Controllers REST com anotações Spring
- Verbos HTTP corretos para cada operação

### RNF03 – Persistência ✅
- Utilizar banco de dados relacional
- Tabelas mínimas: Usuário, Tópico, Curso

**Implementação:**
- Spring Data JPA
- MySQL como banco de dados
- Entidades JPA mapeadas

### RNF04 – Integridade de Dados ✅
- Relacionamento obrigatório:
  - Um tópico pertence a um usuário
  - Um tópico pertence a um curso

**Implementação:**
- Relacionamentos `@ManyToOne` com `nullable = false`
- Foreign keys no banco de dados

### RNF05 – Desempenho ✅
- Listagem de tópicos deve suportar paginação
- Respostas devem ter tempo aceitável (< 2s em ambiente local)

**Implementação:**
- Paginação com `Pageable` do Spring Data
- Queries otimizadas com JOIN FETCH

### RNF06 – Padronização de Respostas ✅
- API deve retornar JSON
- Utilizar códigos HTTP adequados: 200, 201, 400, 401, 403, 404

**Implementação:**
- `@RestController` retorna JSON automaticamente
- ResponseEntity com status codes apropriados

### RNF07 – Documentação ✅
- A API deve possuir documentação (Swagger/OpenAPI)
- Deve conter um README explicando:
  - Tecnologias usadas
  - Como rodar o projeto
  - Endpoints
  - Autenticação
  - Exemplos de requisição

**Implementação:**
- SpringDoc OpenAPI (Swagger UI)
- README.md completo com exemplos

### RNF08 – Boas Práticas ✅
- Arquitetura em camadas (Controller, Service, Repository)
- Separação de responsabilidades
- Tratamento global de exceções

**Implementação:**
- Pacotes organizados por camada
- Services com lógica de negócio
- GlobalExceptionHandler

## 📌 Regras de Negócio (Críticas)

✅ Apenas pessoas usuárias autenticadas podem criar tópicos  
✅ Apenas a pessoa autora pode editar ou deletar seu tópico  
✅ A data de criação não deve ser informada pelo cliente  
✅ Todo tópico deve estar vinculado a um curso existente  
✅ Não permitir duplicação exata de título + mensagem  

## ✅ Status da Implementação

**Todos os requisitos foram implementados com sucesso!**

- ✅ Cadastro e autenticação de usuários
- ✅ CRUD completo de tópicos
- ✅ Segurança com JWT
- ✅ Validação de dados
- ✅ Controle de acesso por autor
- ✅ Paginação
- ✅ Tratamento de exceções
- ✅ Documentação Swagger
- ✅ Arquitetura em camadas
- ✅ Boas práticas de código
