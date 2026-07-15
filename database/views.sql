-- =====================================================================
-- Hospital Management System - Vistas para Reportes
-- =====================================================================
USE hospital_db;

-- Vista detalle de citas (para pantalla de Citas y Reporte de Citas)
CREATE OR REPLACE VIEW vw_citas_detalle AS
SELECT
    c.id_cita,
    c.fecha_hora,
    c.estado,
    c.motivo,
    p.id_paciente,
    CONCAT(p.nombre, ' ', p.apellido) AS paciente,
    p.dni AS paciente_dni,
    m.id_medico,
    CONCAT(m.nombre, ' ', m.apellido) AS medico,
    e.nombre AS especialidad
FROM citas c
JOIN pacientes p ON p.id_paciente = c.id_paciente
JOIN medicos m ON m.id_medico = c.id_medico
JOIN especialidades e ON e.id_especialidad = m.id_especialidad;

-- Vista detalle de pagos (para Reporte de Ingresos)
CREATE OR REPLACE VIEW vw_pagos_detalle AS
SELECT
    pg.id_pago,
    pg.fecha_pago,
    pg.monto,
    pg.metodo_pago,
    pg.tipo_seguro_aplicado,
    pg.estado,
    pg.referencia_transaccion,
    pa.id_paciente,
    CONCAT(pa.nombre, ' ', pa.apellido) AS paciente,
    pg.id_cita
FROM pagos pg
JOIN pacientes pa ON pa.id_paciente = pg.id_paciente;

-- Vista de ingresos agrupados por mes
CREATE OR REPLACE VIEW vw_ingresos_por_mes AS
SELECT
    YEAR(fecha_pago) AS anio,
    MONTH(fecha_pago) AS mes,
    metodo_pago,
    SUM(monto) AS total_ingresos,
    COUNT(*) AS cantidad_pagos
FROM pagos
WHERE estado = 'PAGADO'
GROUP BY YEAR(fecha_pago), MONTH(fecha_pago), metodo_pago;

-- Vista detalle de historias clinicas
CREATE OR REPLACE VIEW vw_historias_detalle AS
SELECT
    h.id_historia,
    h.diagnostico,
    h.tratamiento,
    h.observaciones,
    h.fecha_registro,
    c.id_cita,
    c.fecha_hora AS fecha_cita,
    CONCAT(p.nombre, ' ', p.apellido) AS paciente,
    CONCAT(m.nombre, ' ', m.apellido) AS medico
FROM historias_clinicas h
JOIN citas c ON c.id_cita = h.id_cita
JOIN pacientes p ON p.id_paciente = c.id_paciente
JOIN medicos m ON m.id_medico = c.id_medico;

-- Vista de medicamentos con stock bajo (< 10 unidades)
CREATE OR REPLACE VIEW vw_medicamentos_stock_bajo AS
SELECT
    id_medicamento,
    nombre,
    stock,
    precio_unitario,
    fecha_vencimiento,
    laboratorio,
    CASE WHEN stock < 10 THEN 'BAJO' ELSE 'NORMAL' END AS nivel_stock
FROM medicamentos
WHERE stock < 10;

-- Vista resumen de medicos por especialidad (para Reporte de Medicos)
CREATE OR REPLACE VIEW vw_medicos_detalle AS
SELECT
    m.id_medico,
    CONCAT(m.nombre, ' ', m.apellido) AS medico,
    m.colegiatura,
    e.nombre AS especialidad,
    m.telefono,
    m.horario_inicio,
    m.horario_fin,
    m.dias_atencion,
    m.activo,
    (SELECT COUNT(*) FROM citas c WHERE c.id_medico = m.id_medico) AS total_citas
FROM medicos m
JOIN especialidades e ON e.id_especialidad = m.id_especialidad;
