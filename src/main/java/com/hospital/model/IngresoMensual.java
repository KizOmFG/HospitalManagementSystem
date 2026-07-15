package com.hospital.model;

import java.math.BigDecimal;

/**
 * DTO de solo lectura para el Reporte de Ingresos (alimentado por la vista
 * SQL vw_ingresos_por_mes). No es una entidad persistente propia.
 */
public record IngresoMensual(int anio, int mes, MetodoPago metodoPago, BigDecimal totalIngresos, int cantidadPagos) {

    public String getPeriodo() {
        return String.format("%04d-%02d", anio, mes);
    }
}
