CREATE DATABASE IF NOT EXISTS mygamesacademy;
USE mygamesacademy;

USE mygamesacademy;

CREATE TABLE proveedor (
    id_proveedor INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL,
    correo VARCHAR(150) NOT NULL,
    CHECK (telefono REGEXP '^[0-9]{9}$')
);

CREATE TABLE videojuego (
    codigo VARCHAR(7) PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    plataforma VARCHAR(20) NOT NULL,
    genero VARCHAR(20) NOT NULL,
    precio_base INT NOT NULL,
    stock INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Pendiente',
    tipo VARCHAR(10) NOT NULL,
    id_proveedor INT NOT NULL,
    FOREIGN KEY (id_proveedor) REFERENCES proveedor(id_proveedor),
    CHECK (codigo REGEXP '^VG-[0-9]{4}$'),
    CHECK (precio_base BETWEEN 1 AND 200000),
    CHECK (stock BETWEEN 0 AND 1000),
    CHECK (plataforma IN ('PC', 'PlayStation', 'Xbox', 'Nintendo')),
    CHECK (genero IN ('Accion', 'Aventura', 'Deportes', 'RPG', 'Estrategia')),
    CHECK (estado IN ('Pendiente', 'Disponible', 'Retirado')),
    CHECK (tipo IN ('Fisico', 'Digital'))
);

CREATE TABLE videojuego_fisico (
    codigo VARCHAR(7) PRIMARY KEY,
    formato VARCHAR(20) NOT NULL,
    condicion VARCHAR(10) NOT NULL,
    FOREIGN KEY (codigo) REFERENCES videojuego(codigo) ON DELETE CASCADE,
    CHECK (formato IN ('DVD', 'Cartucho', 'Blu-ray')),
    CHECK (condicion IN ('Nuevo', 'Usado'))
);

CREATE TABLE videojuego_digital (
    codigo VARCHAR(7) PRIMARY KEY,
    tamano_gb DECIMAL(6,2) NOT NULL,
    tipo_licencia VARCHAR(20) NOT NULL,
    FOREIGN KEY (codigo) REFERENCES videojuego(codigo) ON DELETE CASCADE,
    CHECK (tamano_gb BETWEEN 0.1 AND 500),
    CHECK (tipo_licencia IN ('Estandar', 'Premium'))
);

SHOW TABLES;

USE mygamesacademy;

INSERT INTO proveedor (nombre, telefono, correo) VALUES ('GameDistribucion', '912345678', 'ventas@gamedistribucion.example');
INSERT INTO proveedor (nombre, telefono, correo) VALUES ('DigitalGames', '923456789', 'contacto@digitalgames.example');
INSERT INTO proveedor (nombre, telefono, correo) VALUES ('PlayMarket', '934567890', 'ventas@playmarket.example');

INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, stock, estado, tipo, id_proveedor) VALUES ('VG-0001', 'God of War', 'PlayStation', 'Accion', 39990, 15, 'Disponible', 'Fisico', 1), ('VG-0002', 'Minecraft', 'PC', 'Aventura', 19990, 50, 'Disponible', 'Digital', 2), ('VG-0003', 'Mario Kart 8', 'Nintendo', 'Deportes', 49990, 10, 'Disponible', 'Fisico', 3), ('VG-0004', 'Elden Ring', 'PC', 'RPG', 45990, 30, 'Pendiente', 'Digital', 2), ('VG-0005', 'Halo Infinite', 'Xbox', 'Accion', 29990, 0, 'Retirado', 'Fisico', 1), ('VG-0006', 'Age of Empires IV', 'PC', 'Estrategia', 34990, 20, 'Disponible', 'Digital', 3);

INSERT INTO videojuego_fisico (codigo, formato, condicion) VALUES ('VG-0001', 'Blu-ray', 'Nuevo'), ('VG-0003', 'Cartucho', 'Nuevo'), ('VG-0005', 'Blu-ray', 'Usado');

INSERT INTO videojuego_digital (codigo, tamano_gb, tipo_licencia) VALUES ('VG-0002', 2.50, 'Estandar'), ('VG-0004', 60.00, 'Premium'), ('VG-0006', 50.00, 'Estandar');

SELECT * FROM proveedor;
SELECT * FROM videojuego;
SELECT * FROM videojuego_fisico;
SELECT * FROM videojuego_digital;