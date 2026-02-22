# 🤝 Guia de Contribuição

Obrigado por considerar contribuir com o Forum Hub!

## 📋 Como Contribuir

### 1. Fork do Projeto
- Faça um fork do repositório
- Clone seu fork localmente

### 2. Crie uma Branch
```bash
git checkout -b feature/minha-funcionalidade
```

### 3. Faça suas Alterações
- Siga os padrões de código do projeto
- Adicione testes se aplicável
- Atualize a documentação

### 4. Commit suas Mudanças
```bash
git add .
git commit -m "feat: adiciona nova funcionalidade"
```

### 5. Push para o GitHub
```bash
git push origin feature/minha-funcionalidade
```

### 6. Abra um Pull Request
- Descreva suas mudanças
- Referencie issues relacionadas

## 📝 Padrões de Commit

Use conventional commits:

- `feat:` - Nova funcionalidade
- `fix:` - Correção de bug
- `docs:` - Documentação
- `style:` - Formatação
- `refactor:` - Refatoração
- `test:` - Testes
- `chore:` - Manutenção

**Exemplos:**
```
feat: adiciona endpoint para listar cursos
fix: corrige validação de email duplicado
docs: atualiza README com novos endpoints
```

## 🎨 Padrões de Código

### Java
- Use Java 17+
- Siga convenções do Google Java Style Guide
- Use Lombok para reduzir boilerplate
- Adicione JavaDoc em métodos públicos complexos

### Spring
- Use injeção de dependência via construtor
- Prefira `@RequiredArgsConstructor` do Lombok
- Use `@Transactional` em operações de escrita
- Separe responsabilidades em camadas

### Nomenclatura
- Classes: PascalCase
- Métodos: camelCase
- Constantes: UPPER_SNAKE_CASE
- Pacotes: lowercase

## ✅ Checklist antes de Submeter PR

- [ ] Código compila sem erros
- [ ] Testes passam (se houver)
- [ ] Documentação atualizada
- [ ] Sem código comentado
- [ ] Sem console.log ou System.out
- [ ] Segue padrões do projeto
- [ ] Commit messages claros

## 🚫 O que NÃO fazer

- ❌ Não commite arquivos de configuração local
- ❌ Não commite senhas ou secrets
- ❌ Não quebre a API existente
- ❌ Não adicione dependências desnecessárias
- ❌ Não ignore os padrões do projeto

## 💡 Ideias de Contribuição

- Adicionar testes unitários
- Implementar sistema de respostas
- Adicionar busca e filtros
- Melhorar documentação
- Adicionar validações extras
- Implementar cache
- Adicionar métricas

## 📞 Dúvidas

Se tiver dúvidas:
- Abra uma issue
- Consulte a documentação
- Entre em contato com os mantenedores

Obrigado por contribuir! 🎉
