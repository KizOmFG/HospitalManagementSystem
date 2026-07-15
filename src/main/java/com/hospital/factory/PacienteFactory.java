package com.hospital.factory;

import com.hospital.model.RolTipo;

public class PacienteFactory extends UsuarioFactory {

    @Override
    protected RolTipo obtenerRol() {
        return RolTipo.PACIENTE;
    }
}
