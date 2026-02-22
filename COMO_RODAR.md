# 🚀 Como Rodar o Projeto Forum Hub

Guia passo a passo para executar o projeto localmente.

## 📋 Pré-requisitos

### 1. Instalar Java 17

**Windows:**
- Baixe o JDK 17 do [Oracle](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) ou [Adoptium](https://adoptium.net/)
- Instale e configure a variável `JAVA_HOME`
- Verifique a instalação:
```bash
java -version
```

### 2. Instalar Maven

**Windows:**
- Baixe o Maven do [site oficial](https://maven.apache.org/download.cgi)
- Extraia e configure a variável de ambiente `PATH`
- Verifique a instalação:
```bash
mvn -version
```

### 3. Instalar MySQL

**Windows:**
- Baixe o [MySQL Installer](https://dev.mysql.com/downloads/installer/)
- Instale o MySQL Server 8.0+
- Configure usuário root e senha
- Verifique se o serviço está rodando

---

## ⚙️ Configuração do Projeto

### Passo 1: Clonar/Baixar o Projeto

Se você ainda não tem o projeto, navegue até a pasta:
```bash
cd C:\Users\Ryzen\Documents\DesafioForumHub
```

### Passo 2: Configurar o Banco de Dados

#### Opção A: Criar banco manualmente

Abra o MySQL Workbench ou linha de comando:

```sql
CREATE DATABASE forumhub;
```

#### Opção B: Deixar o Spring criar automaticamente

O Spring Boot está configurado para criar o banco automaticamente se ele não existir.

### Passo 3: Configurar Credenciais

Edite o arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=root
spring.datasource.password=SUA_SENHA_AQUI
```

### Passo 4: Instalar Dependências

```bash
mvn clean install
```

Isso irá:
- Baixar todas as dependências do Maven
- Compilar o projeto
- Executar os testes (se houver)

---

## ▶️ Executar a Aplicação

### Opção 1: Via Maven (Recomendado para Desenvolvimento)

```bash
mvn spring-boot:run
```

### Opção 2: Via JAR (Recomendado para Produção)

```bash
# Compilar o projeto
mvn clean package

# Executar o JAR
java -jar target/forumhub-1.0.0.jar
```

### Opção 3: Via IDE (IntelliJ IDEA / Eclipse)

1. Importe o projeto como projeto Maven
2. Aguarde o download das dependências
3. Execute a classe `ForumHubApplication.java`

---

## ✅ Verificar se Está Funcionando

### 1. Verificar logs no console

Você deve ver algo como:

```
Started ForumHubApplication in 3.456 seconds
Tomcat started on port(s): 8080 (http)
```

### 2. Acessar o Swagger

Abra o navegador e acesse:
```
http://localhost:8080/swagger-ui.html
```

### 3. Testar um endpoint público

```bash
curl http://localhost:8080/cursos
```

Deve retornar a lista de cursos (pode estar vazia inicialmente).

---

## 🗄️ Popular o Banco com Dados Iniciais

### Inserir Cursos

Execute o script SQL ou use o arquivo `database/schema.sql`:

```sql
USE forumhub;

INSERT INTO cursos (nome, categoria) VALUES 
('Spring Boot', 'BACK_END'),
('React', 'FRONT_END'),
('Java Avançado', 'PROGRAMACAO'),
('Angular', 'FRONT_END'),
('DevOps com Docker', 'DEVOPS'),
('Python para Data Science', 'DATA_SCIENCE'),
('UX/UI Design', 'UX_DESIGN'),
('Gestão Ágil', 'INOVACAO_GESTAO');
```

---

## 🧪 Testar a API

### Usando o Swagger UI

1. Acesse: `http://localhost:8080/swagger-ui.html`
2. Clique em "Auth" → "POST /auth/cadastro"
3. Clique em "Try it out"
4. Preencha os dados e execute
5. Faça login em "POST /auth/login"
6. Copie o token retornado
7. Clique no botão "Authorize" no topo da página
8. Cole o token (sem "Bearer", apenas o token)
9. Agora você pode testar os endpoints protegidos!

### Usando cURL

Veja exemplos completos em `EXEMPLOS_REQUISICOES.md`

### Usando Postman/Insomnia

1. Importe a coleção (se disponível)
2. Configure a variável `base_url` como `http://localhost:8080`
3. Siga o fluxo: Cadastro → Login → Criar Tópico

---

## 🐛 Problemas Comuns

### Erro: "Access denied for user 'root'@'localhost'"

**Solução:** Verifique as credenciais do MySQL em `application.properties`

### Erro: "Unknown database 'forumhub'"

**Solução:** Crie o banco de dados manualmente:
```sql
CREATE DATABASE forumhub;
```

### Erro: "Port 8080 is already in use"

**Solução:** Mude a porta em `application.properties`:
```properties
server.port=8081
```

### Erro: "Could not resolve dependencies"

**Solução:** Limpe o cache do Maven:
```bash
mvn clean
mvn dependency:purge-local-repository
mvn install
```

### Erro: "JWT token is expired"

**Solução:** Faça login novamente para obter um novo token

---

## 🛑 Parar a Aplicação

- Se rodando via Maven: Pressione `Ctrl + C`
- Se rodando via JAR: Pressione `Ctrl + C` ou feche o terminal
- Se rodando via IDE: Clique no botão "Stop" da IDE

---

## 📊 Verificar o Banco de Dados

### Via MySQL Workbench

1. Conecte ao servidor MySQL
2. Selecione o banco `forumhub`
3. Execute queries para verificar os dados:

```sql
SELECT * FROM usuarios;
SELECT * FROM cursos;
SELECT * FROM topicos;
```

### Via Linha de Comando

```bash
mysql -u root -p
USE forumhub;
SHOW TABLES;
SELECT * FROM topicos;
```

---

## 🎯 Próximos Passos

Após rodar o projeto com sucesso:

1. ✅ Acesse o Swagger UI
2. ✅ Cadastre um usuário
3. ✅ Faça login e copie o token
4. ✅ Crie alguns tópicos
5. ✅ Teste todas as operações CRUD
6. ✅ Verifique os dados no banco

---

## 📞 Suporte

Para dúvidas ou problemas:
- Consulte a documentação no `README.md`
- Veja exemplos em `EXEMPLOS_REQUISICOES.md`
- Verifique os requisitos em `REQUISITOS.md`
