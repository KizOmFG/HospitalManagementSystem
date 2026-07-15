package com.hospital.controller;

import com.hospital.facade.CitaFacade;
import com.hospital.interfaces.CitaService;
import com.hospital.model.Cita;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Unico punto de entrada de la vista hacia el modulo de Citas: delega toda
 * la orquestacion de alto nivel a {@link CitaFacade} (Facade) y usa
 * {@link CitaService} solo para operaciones de solo lectura (listar).
 */
public class CitaController {

    private final CitaFacade citaFacade;
    private final CitaService citaService;

    public CitaController(CitaFacade citaFacade, CitaService citaService) {
        this.citaFacade = citaFacade;
        this.citaService = citaService;
    }

    public Cita registrarCita(Integer idPaciente, Integer idMedico, LocalDateTime fechaHora, String motivo,
                              Integer idUsuarioRegistro) {
        return citaFacade.registrarCita(idPaciente, idMedico, fechaHora, motivo, idUsuarioRegistro);
    }

    public Cita modificarCita(Integer idCita, LocalDateTime nuevaFechaHora, String nuevoMotivo) {
        return citaFacade.modificarCita(idCita, nuevaFechaHora, nuevoMotivo);
    }

    public Cita cancelarCita(Integer idCita) {
        return citaFacade.cancelarCita(idCita);
    }

    public List<Cita> listarTodos() {
        return citaService.listarTodos();
    }

    public List<Cita> listarPorPaciente(Integer idPaciente) {
        return citaService.listarPorPaciente(idPaciente);
    }

    public List<Cita> listarPorMedico(Integer idMedico) {
        return citaService.listarPorMedico(idMedico);
    }
}
