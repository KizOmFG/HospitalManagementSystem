package com.hospital.controller;

import com.hospital.interfaces.HistoriaClinicaService;
import com.hospital.model.HistoriaClinica;

import java.util.List;

public class HistoriaClinicaController {

    private final HistoriaClinicaService historiaClinicaService;

    public HistoriaClinicaController(HistoriaClinicaService historiaClinicaService) {
        this.historiaClinicaService = historiaClinicaService;
    }

    public HistoriaClinica crear(HistoriaClinica historia) {
        return historiaClinicaService.crear(historia);
    }

    public HistoriaClinica actualizar(Integer id, HistoriaClinica historia) {
        return historiaClinicaService.actualizar(id, historia);
    }

    public HistoriaClinica buscarPorCita(Integer idCita) {
        return historiaClinicaService.buscarPorCita(idCita);
    }

    public List<HistoriaClinica> listarPorPaciente(Integer idPaciente) {
        return historiaClinicaService.listarPorPaciente(idPaciente);
    }
}
