-- Script SQL para inserir dados iniciais de cursos
-- Executado automaticamente pelo Spring Boot na inicialização

INSERT INTO cursos (nome, categoria) VALUES 
('Spring Boot', 'BACK_END'),
('React', 'FRONT_END'),
('Java Avançado', 'PROGRAMACAO'),
('Angular', 'FRONT_END'),
('DevOps com Docker', 'DEVOPS'),
('Python para Data Science', 'DATA_SCIENCE'),
('UX/UI Design', 'UX_DESIGN'),
('Gestão Ágil', 'INOVACAO_GESTAO')
ON DUPLICATE KEY UPDATE nome=nome;
