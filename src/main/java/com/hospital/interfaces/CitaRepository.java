package com.hospital.interfaces;

import com.hospital.model.Cita;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaRepository extends CrudRepository<Cita, Integer> {
    List<Cita> findByPaciente(Integer idPaciente);

    List<Cita> findByMedico(Integer idMedico);

    boolean existeConflictoHorario(Integer idMedico, LocalDateTime fechaHora);
}
