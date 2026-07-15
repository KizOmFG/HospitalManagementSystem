package com.hospital.interfaces;

import com.hospital.model.Cita;

import java.time.LocalDateTime;
import java.util.List;

public interface CitaService extends CrudService<Cita, Integer> {
    List<Cita> listarPorPaciente(Integer idPaciente);

    List<Cita> listarPorMedico(Integer idMedico);

    boolean estaDisponible(Integer idMedico, LocalDateTime fechaHora);

    Cita cancelar(Integer idCita);
}
