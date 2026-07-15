-- =====================================================================
-- Hospital Management System - Datos de prueba (seed data)
-- =====================================================================
USE hospital_db;

-- Roles
INSERT INTO roles (nombre_rol, descripcion) VALUES
('ADMINISTRADOR', 'Administra el sistema completo'),
('DOCTOR', 'Atiende citas y registra historias clinicas'),
('RECEPCIONISTA', 'Registra pacientes, citas y pagos'),
('PACIENTE', 'Consulta sus propias citas e historial');

-- Usuarios (password para todos en texto plano antes de hash: "Hospital123")
-- password_hash = SHA-256("Hospital123") generado por util.PasswordUtil
INSERT INTO usuarios (nombre, apellido, email, username, password_hash, id_rol, activo) VALUES
('Ana', 'Torres', 'admin@hospital.com', 'admin', '551aaa24f219cbc3f5978e796def1521b92577e079e803bb7d2dc8d38402db5d', 1, TRUE),
('Carlos', 'Ramirez', 'carlos.ramirez@hospital.com', 'cramirez', '551aaa24f219cbc3f5978e796def1521b92577e079e803bb7d2dc8d38402db5d', 2, TRUE),
('Lucia', 'Fernandez', 'lucia.fernandez@hospital.com', 'lfernandez', '551aaa24f219cbc3f5978e796def1521b92577e079e803bb7d2dc8d38402db5d', 2, TRUE),
('Rosa', 'Diaz', 'rosa.diaz@hospital.com', 'rdiaz', '551aaa24f219cbc3f5978e796def1521b92577e079e803bb7d2dc8d38402db5d', 3, TRUE);

-- Especialidades
INSERT INTO especialidades (nombre, descripcion) VALUES
('Cardiologia', 'Enfermedades del corazon y sistema circulatorio'),
('Pediatria', 'Atencion medica infantil'),
('Dermatologia', 'Enfermedades de la piel'),
('Traumatologia', 'Lesiones musculo-esqueleticas'),
('Medicina General', 'Atencion medica general');

-- Medicos
INSERT INTO medicos (id_usuario, id_especialidad, nombre, apellido, colegiatura, telefono, horario_inicio, horario_fin, dias_atencion, activo) VALUES
(2, 1, 'Carlos', 'Ramirez', 'CMP-10234', '987654321', '08:00:00', '14:00:00', 'LUN,MAR,MIE,JUE,VIE', TRUE),
(3, 2, 'Lucia', 'Fernandez', 'CMP-10567', '987654322', '09:00:00', '16:00:00', 'LUN,MIE,VIE', TRUE),
(NULL, 3, 'Jorge', 'Salazar', 'CMP-10890', '987654323', '08:00:00', '13:00:00', 'MAR,JUE', TRUE),
(NULL, 4, 'Patricia', 'Vega', 'CMP-11023', '987654324', '10:00:00', '18:00:00', 'LUN,MAR,MIE,JUE,VIE', TRUE),
(NULL, 5, 'Miguel', 'Chavez', 'CMP-11456', '987654325', '08:00:00', '20:00:00', 'LUN,MAR,MIE,JUE,VIE,SAB', TRUE);

-- Pacientes (variando tipo_seguro para ejercitar las 4 estrategias de costo)
INSERT INTO pacientes (id_usuario, dni, nombre, apellido, fecha_nacimiento, telefono, direccion, email, tipo_seguro, activo) VALUES
(NULL, '71234567', 'Maria', 'Gonzales', '1990-05-14', '911111111', 'Av. Los Pinos 123', 'maria.gonzales@mail.com', 'PARTICULAR', TRUE),
(NULL, '72345678', 'Jose', 'Perez', '1985-08-22', '911111112', 'Jr. Las Flores 456', 'jose.perez@mail.com', 'ESSALUD', TRUE),
(NULL, '73456789', 'Rosa', 'Martinez', '1978-01-30', '911111113', 'Calle Sol 789', 'rosa.martinez@mail.com', 'SIS', TRUE),
(NULL, '74567890', 'Pedro', 'Lopez', '1995-11-02', '911111114', 'Av. Central 321', 'pedro.lopez@mail.com', 'SEGURO_PRIVADO', TRUE),
(NULL, '75678901', 'Sofia', 'Castro', '2000-03-18', '911111115', 'Jr. Amazonas 654', 'sofia.castro@mail.com', 'PARTICULAR', TRUE),
(NULL, '76789012', 'Luis', 'Rodriguez', '1988-07-09', '911111116', 'Av. La Marina 987', 'luis.rodriguez@mail.com', 'ESSALUD', TRUE),
(NULL, '77890123', 'Elena', 'Vargas', '1993-09-25', '911111117', 'Calle Union 147', 'elena.vargas@mail.com', 'SIS', TRUE),
(NULL, '78901234', 'Diego', 'Mendoza', '1982-12-11', '911111118', 'Av. Brasil 258', 'diego.mendoza@mail.com', 'SEGURO_PRIVADO', TRUE);

-- Medicamentos
INSERT INTO medicamentos (nombre, descripcion, stock, precio_unitario, fecha_vencimiento, laboratorio) VALUES
('Paracetamol 500mg', 'Analgesico y antipiretico', 200, 0.50, '2027-06-30', 'Farma Peru'),
('Ibuprofeno 400mg', 'Antiinflamatorio', 150, 0.80, '2027-03-15', 'Genfar'),
('Amoxicilina 500mg', 'Antibiotico', 100, 1.20, '2026-12-01', 'Bayer'),
('Loratadina 10mg', 'Antialergico', 80, 0.60, '2027-09-20', 'Farma Peru'),
('Omeprazol 20mg', 'Protector gastrico', 90, 1.00, '2027-01-10', 'Genfar'),
('Metformina 850mg', 'Antidiabetico', 60, 0.90, '2026-11-05', 'Bayer'),
('Losartan 50mg', 'Antihipertensivo', 70, 1.10, '2027-04-18', 'Farma Peru'),
('Salbutamol Inhalador', 'Broncodilatador', 8, 15.00, '2026-08-22', 'Genfar'),
('Cetirizina 10mg', 'Antialergico', 5, 0.70, '2027-02-14', 'Bayer'),
('Diclofenaco 50mg', 'Antiinflamatorio', 120, 0.55, '2027-07-30', 'Farma Peru');

-- Citas (mezcla de fechas pasadas y futuras, distintos estados)
INSERT INTO citas (id_paciente, id_medico, fecha_hora, estado, motivo, id_usuario_registro) VALUES
(1, 1, '2026-06-10 09:00:00', 'ATENDIDA', 'Dolor en el pecho', 4),
(2, 2, '2026-06-12 10:30:00', 'ATENDIDA', 'Control pediatrico', 4),
(3, 3, '2026-06-15 11:00:00', 'ATENDIDA', 'Revision de piel', 4),
(4, 4, '2026-06-20 15:00:00', 'CANCELADA', 'Dolor de rodilla', 4),
(5, 5, '2026-07-01 08:30:00', 'ATENDIDA', 'Chequeo general', 4),
(6, 1, '2026-07-15 09:30:00', 'PROGRAMADA', 'Control cardiologico', 4),
(7, 2, '2026-07-20 10:00:00', 'PROGRAMADA', 'Vacunacion', 4),
(8, 4, '2026-07-25 16:00:00', 'CONFIRMADA', 'Dolor de espalda', 4);

-- Historias clinicas (solo para citas ATENDIDA)
INSERT INTO historias_clinicas (id_cita, diagnostico, tratamiento, observaciones) VALUES
(1, 'Angina de pecho leve', 'Reposo y control de presion arterial', 'Se recomienda seguimiento en 1 mes'),
(2, 'Resfrio comun', 'Paracetamol cada 8 horas por 3 dias', 'Sin complicaciones'),
(3, 'Dermatitis leve', 'Crema hidrocortisona topica', 'Evitar exposicion solar prolongada'),
(5, 'Paciente sano', 'Ninguno', 'Chequeo anual satisfactorio');

-- Pagos (cubriendo los 4 metodos de pago)
INSERT INTO pagos (id_cita, id_paciente, monto, metodo_pago, tipo_seguro_aplicado, estado, referencia_transaccion) VALUES
(1, 1, 80.00, 'VISA', 'PARTICULAR', 'PAGADO', 'TXN-VISA-0001'),
(2, 2, 20.00, 'MASTERCARD', 'ESSALUD', 'PAGADO', 'TXN-MC-0002'),
(3, 3, 0.00, 'YAPE', 'SIS', 'PAGADO', 'TXN-YAPE-0003'),
(5, 5, 60.00, 'PLIN', 'PARTICULAR', 'PAGADO', 'TXN-PLIN-0005');
