-- DML: Datos semilla iniciales

INSERT INTO categoria (nombre, descripcion, tarifa_base) VALUES
('Económico', 'Vehículo compacto y económico', 25.00),
('Sedán', 'Vehículo mediano familiar', 40.00),
('SUV', 'Vehículo todo terreno', 60.00)
ON CONFLICT (nombre) DO NOTHING;

INSERT INTO empleado (nombre_completo, numero_empleado, fecha_nacimiento, telefono, username, password, rol, activo) VALUES
('Juan Pérez García', 'EMP-001', '1985-03-15', '555-1001', 'jperez', '$2a$10$N.zmdr9k7uOCQb3175FKa.O3nYV5Kz7v6J8K9L0M1N2O3P4Q5R6S', 'EMPLOYEE', TRUE),
('María López Sánchez', 'EMP-002', '1990-07-22', '555-1002', 'mlopez', '$2a$10$N.zmdr9k7uOCQb3175FKa.O3nYV5Kz7v6J8K9L0M1N2O3P4Q5R6S', 'EMPLOYEE', TRUE)
ON CONFLICT (username) DO NOTHING;

INSERT INTO cliente (nombre_completo, direccion, fecha_nacimiento, telefono) VALUES
('Carlos Ramírez', 'Av. Principal 123, Ciudad', '1980-01-10', '555-2001'),
('Ana Torres', 'Calle Secundaria 456, Ciudad', '1988-05-20', '555-2002'),
('Luis Mendoza', 'Boulevard Central 789, Ciudad', '1992-11-05', '555-2003');

INSERT INTO vehiculo (placa, marca, modelo, anio, categoria_id, estado, disponible) VALUES
('ABC-123', 'Toyota', 'Yaris', 2020, 1, 'DISPONIBLE', TRUE),
('DEF-456', 'Honda', 'Civic', 2021, 2, 'DISPONIBLE', TRUE),
('GHI-789', 'Chevrolet', 'Tracker', 2022, 3, 'DISPONIBLE', TRUE),
('JKL-012', 'Nissan', 'Versa', 2019, 1, 'DISPONIBLE', TRUE),
('MNO-345', 'Hyundai', 'Accent', 2020, 2, 'EN_MANTENIMIENTO', FALSE)
ON CONFLICT (placa) DO NOTHING;
