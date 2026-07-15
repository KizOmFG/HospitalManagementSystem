package com.hospital.interfaces;

import com.hospital.model.Paciente;

public interface PacienteService extends CrudService<Paciente, Integer> {
    Paciente buscarPorDni(String dni);
}
