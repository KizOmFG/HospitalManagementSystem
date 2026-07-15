package com.hospital.interfaces;

import com.hospital.model.Paciente;

import java.util.Optional;

public interface PacienteRepository extends CrudRepository<Paciente, Integer> {
    Optional<Paciente> findByDni(String dni);
}
