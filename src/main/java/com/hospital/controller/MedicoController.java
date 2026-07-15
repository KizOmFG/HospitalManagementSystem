package com.hospital.controller;

import com.hospital.interfaces.EspecialidadService;
import com.hospital.interfaces.MedicoService;
import com.hospital.model.Especialidad;
import com.hospital.model.Medico;

import java.util.List;

public class MedicoController {

    private final MedicoService medicoService;
    private final EspecialidadService especialidadService;

    public MedicoController(MedicoService medicoService, EspecialidadService especialidadService) {
        this.medicoService = medicoService;
        this.especialidadService = especialidadService;
    }

    public Medico crear(Medico medico) {
        return medicoService.crear(medico);
    }

    public Medico actualizar(Integer id, Medico medico) {
        return medicoService.actualizar(id, medico);
    }

    public void eliminar(Integer id) {
        medicoService.eliminar(id);
    }

    public Medico obtenerPorId(Integer id) {
        return medicoService.obtenerPorId(id);
    }

    public List<Medico> listarTodos() {
        return medicoService.listarTodos();
    }

    public List<Especialidad> listarEspecialidades() {
        return especialidadService.listarTodos();
    }
}
