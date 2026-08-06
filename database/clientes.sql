CREATE DATABASE IF NOT EXISTS GESTOR_CLIENTES;
USE GESTOR_CLIENTES;

CREATE TABLE CLIENTES (
    IdCliente INT AUTO_INCREMENT PRIMARY KEY,
    Nombre    VARCHAR(80) NOT NULL,
    Cedula    VARCHAR(15) NOT NULL UNIQUE,
    Correo    VARCHAR(100),
    Telefono  VARCHAR(20)
);

INSERT INTO CLIENTES (Nombre, Cedula, Correo, Telefono) VALUES
('Patricia Lopez', '112340987', 'patricia@correo.com', '8811-0011'),
('Jorge Castillo', '204560123', 'jorge@correo.com', '8811-0022');
