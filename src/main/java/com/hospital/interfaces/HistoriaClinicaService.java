package com.hospital.interfaces;

import com.hospital.model.HistoriaClinica;

import java.util.List;

public interface HistoriaClinicaService extends CrudService<HistoriaClinica, Integer> {
    HistoriaClinica buscarPorCita(Integer idCita);

    List<HistoriaClinica> listarPorPaciente(Integer idPaciente);
}
