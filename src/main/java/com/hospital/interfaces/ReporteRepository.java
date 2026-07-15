package com.hospital.interfaces;

import com.hospital.model.IngresoMensual;

import java.util.List;

public interface ReporteRepository {
    List<IngresoMensual> findIngresosPorMes();
}
