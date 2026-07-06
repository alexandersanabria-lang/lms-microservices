CREATE DATABASE IF NOT EXISTS usuarios_db;
USE usuarios_db;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) DEFAULT 'ESTUDIANTE',
    fecha_registro DATETIME
);

INSERT INTO usuarios (nombre, email, password, rol, fecha_registro) VALUES
('Alex Sanabria', 'alex@tecsup.edu.pe', '12345', 'ESTUDIANTE', NOW()),
('William Rojas', 'william@tecsup.edu.pe', '12345', 'ESTUDIANTE', NOW());
