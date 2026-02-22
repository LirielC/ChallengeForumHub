-- Schema do Banco de Dados Forum Hub

-- Criar banco de dados
CREATE DATABASE IF NOT EXISTS forumhub;
USE forumhub;

-- Tabela de Usuários
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    INDEX idx_email (email)
);

-- Tabela de Cursos
CREATE TABLE IF NOT EXISTS cursos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE,
    categoria VARCHAR(50) NOT NULL,
    INDEX idx_nome (nome)
);

-- Tabela de Tópicos
CREATE TABLE IF NOT EXISTS topicos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    mensagem TEXT NOT NULL,
    data_criacao DATETIME NOT NULL,
    status VARCHAR(20) NOT NULL,
    autor_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,
    FOREIGN KEY (autor_id) REFERENCES usuarios(id),
    FOREIGN KEY (curso_id) REFERENCES cursos(id),
    INDEX idx_data_criacao (data_criacao),
    INDEX idx_autor (autor_id),
    INDEX idx_curso (curso_id)
);

-- Inserir cursos iniciais
INSERT INTO cursos (nome, categoria) VALUES 
('Spring Boot', 'BACK_END'),
('React', 'FRONT_END'),
('Java Avançado', 'PROGRAMACAO'),
('Angular', 'FRONT_END'),
('DevOps com Docker', 'DEVOPS'),
('Python para Data Science', 'DATA_SCIENCE'),
('UX/UI Design', 'UX_DESIGN'),
('Gestão Ágil', 'INOVACAO_GESTAO');
