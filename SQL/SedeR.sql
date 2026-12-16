CREATE DATABASE IF NOT EXISTS SedeR;
USE SedeR;

CREATE TABLE IF NOT EXISTS equipos (
    codigo_equipo INT PRIMARY KEY,
    nombre VARCHAR(100),
    marca VARCHAR(100),
    modelo VARCHAR(100),
    ram INT,
    disco_duro INT,
    tipo_disco VARCHAR(50),
    cpu VARCHAR(100),
    gpu VARCHAR(100),
    falla VARCHAR(255),
    estado BOOLEAN
);

CREATE TABLE IF NOT EXISTS repuestos (
    codigo INT PRIMARY KEY,
    nombre VARCHAR(100),
    marca VARCHAR(100),
    stock INT,
    valor INT
);
    
