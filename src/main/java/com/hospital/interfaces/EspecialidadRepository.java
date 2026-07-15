package com.hospital.interfaces;

import com.hospital.model.Especialidad;

import java.util.Optional;

public interface EspecialidadRepository extends CrudRepository<Especialidad, Integer> {
    Optional<Especialidad> findByNombre(String nombre);
}
