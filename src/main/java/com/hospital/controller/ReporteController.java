package com.hospital.controller;

import com.hospital.interfaces.ReporteService;
import com.hospital.model.Cita;
import com.hospital.model.IngresoMensual;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;

import java.util.List;

public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    public List<Paciente> reportePacientes() {
        return reporteService.reportePacientes();
    }

    public List<Medico> reporteMedicos() {
        return reporteService.reporteMedicos();
    }

    public List<Cita> reporteCitas() {
        return reporteService.reporteCitas();
    }

    public List<IngresoMensual> reporteIngresos() {
        return reporteService.reporteIngresos();
    }
}
