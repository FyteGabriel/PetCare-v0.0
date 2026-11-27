INSERT INTO clientes (id, nombre, vip) VALUES
    (1, 'Ana Pérez', true),
    (2, 'Bruno Rojas', false),
    (3, 'Carla Torres', false),
    (4, 'Diego López', false),
    (5, 'Elena Mendoza', true);

INSERT INTO categorias (id, nombre) VALUES
    (1, 'Consultas'), (2, 'Vacunas'), (3, 'Higiene'), (4, 'Prevención'), (5, 'Odontología');

INSERT INTO mascotas (id, nombre, activo, cliente_id) VALUES
    (1, 'Luna', true, 1), (2, 'Max', true, 2), (3, 'Nala', true, 3),
    (4, 'Kira', true, 4), (5, 'Coco', true, 5);

INSERT INTO servicios (id, nombre, precio, activo, categoria_id) VALUES
    (1, 'Consulta general', 100.00, true, 1),
    (2, 'Vacunación', 80.00, true, 2),
    (3, 'Baño y limpieza', 60.00, true, 3),
    (4, 'Desparasitación', 50.00, true, 4),
    (5, 'Revisión dental', 120.00, true, 5);

SET @hoy_lima = DATE(UTC_TIMESTAMP() - INTERVAL 5 HOUR);

INSERT INTO citas (mascota_id, servicio_id, fecha_hora, estado, diagnostico, monto_final) VALUES
    (1, 2, TIMESTAMP(@hoy_lima + INTERVAL 1 DAY, '09:00:00'), 'PROGRAMADA', NULL, 68.00),
    (2, 5, TIMESTAMP(@hoy_lima + INTERVAL 2 DAY, '09:30:00'), 'PROGRAMADA', NULL, 120.00),
    (3, 3, TIMESTAMP(@hoy_lima - INTERVAL 3 DAY, '10:30:00'), 'ATENDIDA', 'Control realizado.', 60.00),
    (4, 4, TIMESTAMP(@hoy_lima - INTERVAL 2 DAY, '11:00:00'), 'CANCELADA', NULL, 50.00),
    (5, 1, TIMESTAMP(@hoy_lima, '00:00:00'), 'ATENDIDA', 'Paciente estable.', 85.00),
    (1, 1, TIMESTAMP(@hoy_lima - INTERVAL 5 DAY, '08:30:00'), 'ATENDIDA', 'Control realizado.', 85.00),
    (2, 2, TIMESTAMP(@hoy_lima - INTERVAL 5 DAY, '09:00:00'), 'ATENDIDA', 'Vacunación aplicada.', 80.00),
    (5, 5, TIMESTAMP(@hoy_lima - INTERVAL 4 DAY, '10:00:00'), 'CANCELADA', NULL, 102.00),
    (3, 1, TIMESTAMP(@hoy_lima - INTERVAL 1 DAY, '08:00:00'), 'ATENDIDA', 'Control realizado.', 100.00),
    (4, 2, TIMESTAMP(@hoy_lima - INTERVAL 1 DAY, '08:30:00'), 'ATENDIDA', 'Vacunación aplicada.', 80.00),
    (5, 4, TIMESTAMP(@hoy_lima - INTERVAL 1 DAY, '09:00:00'), 'ATENDIDA', 'Control preventivo.', 42.50);
