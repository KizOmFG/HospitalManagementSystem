package com.hospital.interfaces;

import com.hospital.model.Medico;

import java.util.List;

public interface MedicoService extends CrudService<Medico, Integer> {
    List<Medico> listarPorEspecialidad(Integer idEspecialidad);
}
