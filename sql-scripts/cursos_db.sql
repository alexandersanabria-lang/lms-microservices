CREATE DATABASE IF NOT EXISTS cursos_db;
USE cursos_db;

CREATE TABLE IF NOT EXISTS cursos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    categoria VARCHAR(100),
    docente VARCHAR(100),
    duracion_horas INT,
    activo BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS contenidos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    tipo VARCHAR(20),
    url VARCHAR(255),
    orden INT,
    curso_id BIGINT,
    FOREIGN KEY (curso_id) REFERENCES cursos(id)
);

INSERT INTO cursos (titulo, descripcion, categoria, docente, duracion_horas, activo) VALUES
('Spring Boot Microservicios', 'Curso de arquitectura distribuida con Spring Cloud', 'Backend', 'R. Coello', 40, true),
('React desde cero', 'Introducción a React y TypeScript', 'Frontend', 'J. Gomez', 30, true);
