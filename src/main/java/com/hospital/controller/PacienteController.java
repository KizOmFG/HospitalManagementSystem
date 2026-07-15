package com.hospital.controller;

import com.hospital.interfaces.PacienteService;
import com.hospital.model.Paciente;

import java.util.List;

public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    public Paciente crear(Paciente paciente) {
        return pacienteService.crear(paciente);
    }

    public Paciente actualizar(Integer id, Paciente paciente) {
        return pacienteService.actualizar(id, paciente);
    }

    public void eliminar(Integer id) {
        pacienteService.eliminar(id);
    }

    public Paciente obtenerPorId(Integer id) {
        return pacienteService.obtenerPorId(id);
    }

    public List<Paciente> listarTodos() {
        return pacienteService.listarTodos();
    }

    public Paciente buscarPorDni(String dni) {
        return pacienteService.buscarPorDni(dni);
    }
}
