-- Script para popular o banco de dados com dados de teste
-- Execute este script após criar o banco de dados

USE forumhub;

-- Inserir cursos
INSERT INTO cursos (nome, categoria) VALUES 
('Spring Boot', 'BACK_END'),
('React', 'FRONT_END'),
('Java Avançado', 'PROGRAMACAO'),
('Angular', 'FRONT_END'),
('DevOps com Docker', 'DEVOPS'),
('Python para Data Science', 'DATA_SCIENCE'),
('UX/UI Design', 'UX_DESIGN'),
('Gestão Ágil', 'INOVACAO_GESTAO'),
('Node.js', 'BACK_END'),
('Vue.js', 'FRONT_END'),
('Kotlin', 'PROGRAMACAO'),
('AWS Cloud', 'DEVOPS')
ON DUPLICATE KEY UPDATE nome=nome;

-- Nota: Usuários e tópicos devem ser criados via API para garantir
-- que as senhas sejam criptografadas corretamente e as regras de negócio
-- sejam aplicadas.
