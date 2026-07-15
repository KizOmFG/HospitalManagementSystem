package com.hospital.interfaces;

import com.hospital.model.HistoriaClinica;

import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaRepository extends CrudRepository<HistoriaClinica, Integer> {
    Optional<HistoriaClinica> findByCita(Integer idCita);

    List<HistoriaClinica> findByPaciente(Integer idPaciente);
}
