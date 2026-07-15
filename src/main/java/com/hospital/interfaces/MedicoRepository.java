package com.hospital.interfaces;

import com.hospital.model.Medico;

import java.util.List;
import java.util.Optional;

public interface MedicoRepository extends CrudRepository<Medico, Integer> {
    Optional<Medico> findByColegiatura(String colegiatura);

    List<Medico> findByEspecialidad(Integer idEspecialidad);
}
