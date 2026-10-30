CREATE TABLE IF NOT EXISTS clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(120) NOT NULL, apellidos VARCHAR(120) NOT NULL,
    telefono VARCHAR(30) NOT NULL, correo VARCHAR(180) NOT NULL UNIQUE,
    vip BOOLEAN NOT NULL, activo BOOLEAN NOT NULL, fecha_registro DATE NOT NULL
);
CREATE TABLE IF NOT EXISTS categorias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL, descripcion VARCHAR(500) NOT NULL, activo BOOLEAN NOT NULL
);
CREATE TABLE IF NOT EXISTS mascotas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL, especie VARCHAR(80) NOT NULL, raza VARCHAR(100) NOT NULL,
    activo BOOLEAN NOT NULL, fecha_nacimiento DATE NOT NULL,
    cliente_id BIGINT NOT NULL, FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);
CREATE TABLE IF NOT EXISTS servicios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL, descripcion VARCHAR(500) NOT NULL,
    precio DECIMAL(12,2) NOT NULL, activo BOOLEAN NOT NULL,
    categoria_id BIGINT NOT NULL, FOREIGN KEY (categoria_id) REFERENCES categorias(id)
);
CREATE TABLE IF NOT EXISTS citas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora TIMESTAMP NOT NULL, motivo VARCHAR(300) NOT NULL, estado VARCHAR(12) NOT NULL,
    diagnostico VARCHAR(1000) NOT NULL, descuento_pct DECIMAL(5,2) NOT NULL,
    monto_final DECIMAL(12,2) NOT NULL, fecha_registro DATE NOT NULL,
    fecha_atencion TIMESTAMP NULL, fecha_cancelacion TIMESTAMP NULL,
    horario_reservado VARCHAR(32) UNIQUE,
    mascota_id BIGINT NOT NULL, servicio_id BIGINT NOT NULL,
    FOREIGN KEY (mascota_id) REFERENCES mascotas(id),
    FOREIGN KEY (servicio_id) REFERENCES servicios(id)
);
