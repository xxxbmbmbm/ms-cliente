CREATE TABLE IF NOT EXISTS cliente (
    id_cliente  BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    apellido    VARCHAR(100) NOT NULL,
    rut         VARCHAR(12)  NOT NULL UNIQUE,
    telefono    VARCHAR(20),
    email       VARCHAR(100),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
