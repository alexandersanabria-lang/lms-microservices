CREATE DATABASE IF NOT EXISTS inscripciones_db;
USE inscripciones_db;

CREATE TABLE IF NOT EXISTS inscripciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,
    fecha_inscripcion DATETIME,
    estado VARCHAR(20) DEFAULT 'INSCRITO',
    porcentaje_avance INT DEFAULT 0
);
