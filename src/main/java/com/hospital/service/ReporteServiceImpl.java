package com.hospital.service;

import com.hospital.interfaces.*;
import com.hospital.model.Cita;
import com.hospital.model.IngresoMensual;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;

import java.util.List;

public class ReporteServiceImpl implements ReporteService {

    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final CitaRepository citaRepository;
    private final ReporteRepository reporteRepository;

    public ReporteServiceImpl(PacienteRepository pacienteRepository, MedicoRepository medicoRepository,
                               CitaRepository citaRepository, ReporteRepository reporteRepository) {
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.citaRepository = citaRepository;
        this.reporteRepository = reporteRepository;
    }

    @Override
    public List<Paciente> reportePacientes() {
        return pacienteRepository.findAll();
    }

    @Override
    public List<Medico> reporteMedicos() {
        return medicoRepository.findAll();
    }

    @Override
    public List<Cita> reporteCitas() {
        return citaRepository.findAll();
    }

    @Override
    public List<IngresoMensual> reporteIngresos() {
        return reporteRepository.findIngresosPorMes();
    }
}
