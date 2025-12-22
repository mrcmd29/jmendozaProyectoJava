CREATE DATABASE sistema_cabanas;
USE sistema_cabanas;

-- Tabla para el Login
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL,
    contrasena VARCHAR(50) NOT NULL
);

-- Tabla para el Registro de Clientes 
CREATE TABLE clientes (
    rut VARCHAR(12) PRIMARY KEY, --
    nombres VARCHAR(100),
    apellidos VARCHAR(100),
    telefono VARCHAR(15),
    saldo INT,
    
    tipo_pago VARCHAR(50), --
    tipo_cabana VARCHAR(50), --
    ocupantes INT, --
    dias_estadia INT,
    
);

CREATE TABLE cabanas ( --no usé esta tabla pero tenia potencial
    id_cabana INT PRIMARY KEY,
    nombre VARCHAR(50),
    precio_dia INT,
    capacidad_maxima INT
);

CREATE TABLE medios_pago (
    id_pago INT AUTO_INCREMENT PRIMARY KEY,
    nombre_pago VARCHAR(50)
);





-- Insertar un usuario de prueba para el formulario de login
INSERT INTO usuarios (usuario, contrasena) VALUES ('admin', '1234');

- Insertamos la configuración de tus cabañas
INSERT INTO cabanas (id_cabana, nombre, precio_dia, capacidad_maxima) VALUES 
(1, 'Cabaña 1 (2 Piezas)', 35000, 4), -- Ejemplo: capacidad 4 personas
(2, 'Cabaña 2 (6 Piezas)', 45000, 8); -- Ejemplo: capacidad 8 personas

-- Insertamos medios de pago generales
INSERT INTO medios_pago (nombre_pago) VALUES ('Efectivo'), ('Transferencia'), ('Débito', ('Crédito');