# 🏛️ Arquitetura do Forum Hub

## 📐 Visão Geral da Arquitetura

```
┌─────────────────────────────────────────────────────────────┐
│                         CLIENTE                              │
│         (Postman, Insomnia, Frontend, Mobile)               │
└─────────────────────┬───────────────────────────────────────┘
                      │ HTTP/JSON
                      │ Bearer Token
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                    SPRING SECURITY                           │
│                   (SecurityFilter)                           │
│              Validação JWT + Autenticação                    │
└─────────────────────┬───────────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                  CAMADA CONTROLLER                           │
│   ┌──────────────┐  ┌──────────────┐  ┌──────────────┐    │
│   │    Auth      │  │    Topico    │  │    Curso     │    │
│   │  Controller  │  │  Controller  │  │  Controller  │    │
│   └──────────────┘  └──────────────┘  └──────────────┘    │
│         │                  │                  │             │
│         └──────────────────┼──────────────────┘             │
└─────────────────────┬───────────────────────────────────────┘
                      │ DTOs
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                   CAMADA SERVICE                             │
│   ┌──────────────┐  ┌──────────────┐  ┌──────────────┐    │
│   │   Usuario    │  │    Topico    │  │    Curso     │    │
│   │   Service    │  │   Service    │  │   Service    │    │
│   └──────────────┘  └──────────────┘  └──────────────┘    │
│         │                  │                  │             │
│         │    Regras de Negócio + Validações  │             │
│         └──────────────────┼──────────────────┘             │
└─────────────────────┬───────────────────────────────────────┘
                      │ Entidades
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                 CAMADA REPOSITORY                            │
│   ┌──────────────┐  ┌──────────────┐  ┌──────────────┐    │
│   │   Usuario    │  │    Topico    │  │    Curso     │    │
│   │  Repository  │  │  Repository  │  │  Repository  │    │
│   └──────────────┘  └──────────────┘  └──────────────┘    │
│                    Spring Data JPA                           │
└─────────────────────┬───────────────────────────────────────┘
                      │ SQL
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                    BANCO DE DADOS                            │
│                       MySQL 8.0+                             │
│   ┌──────────────┐  ┌──────────────┐  ┌──────────────┐    │
│   │   usuarios   │  │   topicos    │  │    cursos    │    │
│   └──────────────┘  └──────────────┘  └──────────────┘    │
└─────────────────────────────────────────────────────────────┘
```

## 🔄 Fluxo de Requisição Autenticada

```
1. Cliente envia requisição
   ↓
2. SecurityFilter intercepta
   ↓
3. Extrai token do header Authorization
   ↓
4. TokenService valida o token
   ↓
5. Se válido: autentica usuário no contexto
   ↓
6. Controller recebe requisição
   ↓
7. Valida dados (Bean Validation)
   ↓
8. Service aplica regras de negócio
   ↓
9. Repository acessa banco de dados
   ↓
10. Retorna resultado até o cliente
```

## 🔐 Fluxo de Autenticação JWT

```
┌─────────┐                                    ┌─────────┐
│ Cliente │                                    │   API   │
└────┬────┘                                    └────┬────┘
     │                                              │
     │  1. POST /auth/login                         │
     │  { email, senha }                            │
     ├─────────────────────────────────────────────>│
     │                                              │
     │                    2. AuthenticationManager  │
     │                       valida credenciais     │
     │                                              │
     │                    3. BCrypt compara senhas  │
     │                                              │
     │                    4. TokenService gera JWT  │
     │                                              │
     │  5. { token: "eyJ...", tipo: "Bearer" }     │
     │<─────────────────────────────────────────────┤
     │                                              │
     │  6. POST /topicos                            │
     │  Authorization: Bearer eyJ...                │
     ├─────────────────────────────────────────────>│
     │                                              │
     │                    7. SecurityFilter valida  │
     │                       token e autentica      │
     │                                              │
     │                    8. Controller processa    │
     │                                              │
     │  9. { id, titulo, mensagem, ... }           │
     │<─────────────────────────────────────────────┤
     │                                              │
```

## 🎯 Padrões de Design Utilizados

### 1. **Repository Pattern**
- Abstração do acesso a dados
- Interfaces JPA Repository
- Queries personalizadas

### 2. **Service Layer Pattern**
- Lógica de negócio centralizada
- Transações gerenciadas
- Reutilização de código

### 3. **DTO Pattern**
- Separação entre entidades e API
- Validação de entrada
- Controle de dados expostos

### 4. **Dependency Injection**
- Injeção via construtor
- Acoplamento fraco
- Facilita testes

### 5. **Exception Handling**
- Tratamento centralizado
- Respostas padronizadas
- Códigos HTTP apropriados

## 🔒 Camadas de Segurança

```
┌─────────────────────────────────────────┐
│  1. HTTPS (Produção)                    │
├─────────────────────────────────────────┤
│  2. CORS Configuration                  │
├─────────────────────────────────────────┤
│  3. Security Filter (JWT Validation)    │
├─────────────────────────────────────────┤
│  4. Spring Security                     │
├─────────────────────────────────────────┤
│  5. Authorization Check (Autor)         │
├─────────────────────────────────────────┤
│  6. Business Rules Validation           │
├─────────────────────────────────────────┤
│  7. Database Constraints                │
└─────────────────────────────────────────┘
```

## 📊 Modelo de Dados Detalhado

```
┌─────────────────────────┐
│       USUARIOS          │
├─────────────────────────┤
│ PK  id (BIGINT)         │
│     nome (VARCHAR)      │
│ UK  email (VARCHAR)     │
│     senha (VARCHAR)     │
│     ativo (BOOLEAN)     │
└───────────┬─────────────┘
            │
            │ 1:N
            │
            ▼
┌─────────────────────────┐         ┌─────────────────────────┐
│        TOPICOS          │    N:1  │        CURSOS           │
├─────────────────────────┤◄────────├─────────────────────────┤
│ PK  id (BIGINT)         │         │ PK  id (BIGINT)         │
│     titulo (VARCHAR)    │         │ UK  nome (VARCHAR)      │
│     mensagem (TEXT)     │         │     categoria (ENUM)    │
│     data_criacao (DT)   │         └─────────────────────────┘
│     status (ENUM)       │
│ FK  autor_id            │
│ FK  curso_id            │
└─────────────────────────┘
```

## 🔄 Ciclo de Vida de uma Requisição

### Exemplo: Criar Tópico

```
1. POST /topicos
   Headers: Authorization: Bearer eyJ...
   Body: { titulo, mensagem, cursoId }
   
2. SecurityFilter
   → Extrai token
   → Valida com TokenService
   → Autentica usuário no contexto
   
3. TopicoController.criar()
   → Recebe CriarTopicoDto
   → Bean Validation valida campos
   → Obtém Usuario autenticado
   
4. TopicoService.criar()
   → Valida duplicação (titulo + mensagem)
   → Busca curso por ID
   → Cria entidade Topico
   → Salva no banco
   
5. TopicoRepository.save()
   → Persiste no MySQL
   → Retorna entidade com ID
   
6. TopicoService
   → Converte para TopicoResponseDto
   
7. TopicoController
   → Retorna ResponseEntity 201 Created
   
8. Cliente recebe JSON com tópico criado
```

## 🎨 Convenções de Código

### Nomenclatura
- **Classes**: PascalCase (ex: `UsuarioService`)
- **Métodos**: camelCase (ex: `buscarPorId`)
- **Constantes**: UPPER_SNAKE_CASE (ex: `JWT_SECRET`)
- **Pacotes**: lowercase (ex: `com.alura.forumhub`)

### Organização de Pacotes
```
com.alura.forumhub
├── config          # Configurações do Spring
├── controller      # Endpoints REST
├── domain          # Entidades e enums
├── dto             # Objetos de transferência
├── exception       # Exceções e handlers
├── repository      # Acesso a dados
├── security        # Segurança JWT
└── service         # Lógica de negócio
```

### Anotações Principais

**JPA:**
- `@Entity` - Marca classe como entidade
- `@Table` - Define nome da tabela
- `@Id` - Chave primária
- `@GeneratedValue` - Auto incremento
- `@ManyToOne` - Relacionamento N:1
- `@JoinColumn` - Coluna de FK

**Spring:**
- `@RestController` - Controller REST
- `@Service` - Camada de serviço
- `@Repository` - Camada de dados
- `@Configuration` - Classe de configuração
- `@Component` - Componente gerenciado

**Validação:**
- `@NotBlank` - Não vazio
- `@NotNull` - Não nulo
- `@Email` - Email válido
- `@Size` - Tamanho mínimo/máximo

**Segurança:**
- `@PreAuthorize` - Autorização prévia
- `@AuthenticationPrincipal` - Usuário autenticado

**Documentação:**
- `@Tag` - Agrupa endpoints
- `@Operation` - Descreve operação
- `@SecurityRequirement` - Indica autenticação

## 🧩 Dependências Principais

| Dependência | Versão | Propósito |
|-------------|--------|-----------|
| Spring Boot | 3.2.2 | Framework base |
| Spring Security | 3.2.2 | Autenticação/Autorização |
| Spring Data JPA | 3.2.2 | Persistência |
| MySQL Connector | 8.x | Driver do banco |
| JJWT | 0.12.3 | Geração/validação JWT |
| Lombok | Latest | Redução de boilerplate |
| SpringDoc | 2.3.0 | Documentação OpenAPI |
| Bean Validation | 3.0 | Validação de dados |

## 🎯 Princípios SOLID Aplicados

**S - Single Responsibility**
- Cada classe tem uma única responsabilidade
- Controllers apenas recebem requisições
- Services contêm lógica de negócio
- Repositories apenas acessam dados

**O - Open/Closed**
- Extensível via interfaces
- Fechado para modificação direta

**L - Liskov Substitution**
- Interfaces bem definidas
- Implementações substituíveis

**I - Interface Segregation**
- Interfaces específicas (Repository)
- Não forçar implementações desnecessárias

**D - Dependency Inversion**
- Dependências via interfaces
- Injeção de dependências
- Inversão de controle (IoC)

## 🔐 Estratégia de Segurança

### Autenticação
1. Usuário envia credenciais
2. Sistema valida com BCrypt
3. Gera token JWT (válido 24h)
4. Cliente armazena token
5. Envia token em todas as requisições

### Autorização
1. SecurityFilter valida token
2. Extrai email do token
3. Carrega usuário do banco
4. Autentica no contexto do Spring
5. Controller acessa usuário autenticado
6. Service valida permissões específicas

### Proteção de Endpoints

**Públicos:**
- POST /auth/login
- POST /auth/cadastro
- GET /topicos
- GET /topicos/{id}
- GET /cursos
- /swagger-ui/**
- /v3/api-docs/**

**Protegidos (Requer JWT):**
- POST /topicos
- PUT /topicos/{id}
- DELETE /topicos/{id}

**Protegidos + Validação de Autoria:**
- PUT /topicos/{id} - Apenas autor
- DELETE /topicos/{id} - Apenas autor

## 📈 Escalabilidade

### Estratégias Implementadas

1. **Stateless Authentication**
   - JWT não requer sessão no servidor
   - Escalável horizontalmente

2. **Paginação**
   - Listagens paginadas
   - Reduz carga no banco

3. **Queries Otimizadas**
   - JOIN FETCH para evitar N+1
   - Índices nas colunas mais consultadas

4. **Connection Pool**
   - HikariCP (padrão do Spring Boot)
   - Reutilização de conexões

### Melhorias Futuras

- Cache (Redis) para tópicos populares
- Rate limiting para prevenir abuso
- CDN para assets estáticos
- Load balancer para múltiplas instâncias
- Database replication (read replicas)

## 🧪 Estratégia de Testes

### Testes Unitários (Recomendado)
- Services com mocks de repositories
- Validação de regras de negócio
- Cobertura > 80%

### Testes de Integração (Recomendado)
- Controllers com banco H2 em memória
- Fluxos completos de API
- Validação de segurança

### Testes de Contrato (Opcional)
- Validação de contratos da API
- Garantir compatibilidade

## 🚀 Deploy

### Ambientes

**Desenvolvimento:**
- MySQL local
- JWT com secret simples
- Logs detalhados

**Produção:**
- MySQL em servidor dedicado
- JWT_SECRET via variável de ambiente
- HTTPS obrigatório
- Logs estruturados
- Monitoramento (Prometheus, Grafana)

### Variáveis de Ambiente Necessárias

```bash
# Banco de Dados
DB_URL=jdbc:mysql://host:3306/forumhub
DB_USERNAME=usuario
DB_PASSWORD=senha_segura

# JWT
JWT_SECRET=chave-super-secreta-minimo-256-bits
JWT_EXPIRATION=86400000

# Servidor
SERVER_PORT=8080
```

## 📊 Monitoramento (Futuro)

### Métricas Importantes
- Tempo de resposta por endpoint
- Taxa de erro (4xx, 5xx)
- Requisições por segundo
- Uso de memória/CPU
- Conexões ativas no banco

### Logs Importantes
- Tentativas de login
- Criação de tópicos
- Erros de autenticação
- Exceções não tratadas

## 🎓 Referências

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [JWT.io](https://jwt.io/)
- [REST API Best Practices](https://restfulapi.net/)
- [Alura - Cursos Spring](https://www.alura.com.br/)
