# ⚡ Início Rápido - Forum Hub

Guia de 5 minutos para rodar e testar a aplicação.

## 🎯 Passo a Passo Rápido

### 1️⃣ Preparar o Banco (2 minutos)

```bash
mysql -u root -p
```

Senha: `reputation13`

Depois execute:

```sql
CREATE DATABASE IF NOT EXISTS forumhub;
USE forumhub;

INSERT INTO cursos (nome, categoria) VALUES 
('Spring Boot', 'BACK_END'),
('React', 'FRONT_END'),
('Java Avançado', 'PROGRAMACAO');

EXIT;
```

### 2️⃣ Iniciar a Aplicação (2 minutos)

**PowerShell:**
```powershell
cd C:\Users\Ryzen\Documents\DesafioForumHub
.\iniciar.ps1
```

**Ou CMD:**
```cmd
cd C:\Users\Ryzen\Documents\DesafioForumHub
iniciar.bat
```

Aguarde até ver: `Started ForumHubApplication`

### 3️⃣ Testar no Swagger (1 minuto)

1. Abra: http://localhost:8080/swagger-ui.html

2. **Cadastrar usuário:**
   - POST /auth/cadastro → Try it out
   ```json
   {
     "nome": "Seu Nome",
     "email": "seu@email.com",
     "senha": "senha123"
   }
   ```

3. **Fazer login:**
   - POST /auth/login → Try it out
   ```json
   {
     "email": "seu@email.com",
     "senha": "senha123"
   }
   ```
   - **COPIE O TOKEN**

4. **Autorizar:**
   - Clique no botão "Authorize" 🔒 no topo
   - Cole o token
   - Clique "Authorize"

5. **Criar tópico:**
   - POST /topicos → Try it out
   ```json
   {
     "titulo": "Meu primeiro tópico",
     "mensagem": "Testando a API!",
     "cursoId": 1
   }
   ```

6. **Listar tópicos:**
   - GET /topicos → Execute
   - Veja seu tópico criado!

## ✅ Pronto!

Sua aplicação está funcionando! 🎉

## 📚 Próximos Passos

- Leia o [README.md](README.md) completo
- Veja [EXEMPLOS_REQUISICOES.md](EXEMPLOS_REQUISICOES.md)
- Consulte [TROUBLESHOOTING.md](TROUBLESHOOTING.md) se tiver problemas

## 🚀 Deploy no GitHub

```bash
git init
git add .
git commit -m "feat: implementação inicial do Forum Hub"
git branch -M main
git remote add origin https://github.com/seu-usuario/forum-hub.git
git push -u origin main
```
