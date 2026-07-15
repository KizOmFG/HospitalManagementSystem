package com.hospital.interfaces;

import com.hospital.model.Cita;
import com.hospital.model.IngresoMensual;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;

import java.util.List;

public interface ReporteService {
    List<Paciente> reportePacientes();

    List<Medico> reporteMedicos();

    List<Cita> reporteCitas();

    List<IngresoMensual> reporteIngresos();
}
