-- Script de Configuração Rápida do Banco de Dados
-- Execute este script para preparar o banco de dados

-- Criar banco de dados
CREATE DATABASE IF NOT EXISTS forumhub;
USE forumhub;

-- Inserir cursos (obrigatório para criar tópicos)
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

-- Verificar cursos inseridos
SELECT * FROM cursos;

-- Mensagem de sucesso
SELECT 'Banco de dados configurado com sucesso!' as Mensagem;
