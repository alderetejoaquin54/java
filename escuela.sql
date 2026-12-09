-- Script SQL para la base de datos 'escuela'

CREATE DATABASE IF NOT EXISTS escuela;
USE escuela;

CREATE TABLE IF NOT EXISTS alumno (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    edad INT NOT NULL
);

-- Registros de prueba iniciales
INSERT INTO alumno (nombre, apellido, edad) VALUES
('Lucas', 'Gonzalez', 21),
('Mariana', 'Lopez', 19),
('Carlos', 'Rodriguez', 23);
