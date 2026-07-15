package com.hospital.controller;

import com.hospital.interfaces.EspecialidadService;
import com.hospital.model.Especialidad;

import java.util.List;

public class EspecialidadController {

    private final EspecialidadService especialidadService;

    public EspecialidadController(EspecialidadService especialidadService) {
        this.especialidadService = especialidadService;
    }

    public Especialidad crear(Especialidad especialidad) {
        return especialidadService.crear(especialidad);
    }

    public Especialidad actualizar(Integer id, Especialidad especialidad) {
        return especialidadService.actualizar(id, especialidad);
    }

    public void eliminar(Integer id) {
        especialidadService.eliminar(id);
    }

    public List<Especialidad> listarTodos() {
        return especialidadService.listarTodos();
    }
}
