package com.hospital.factory;

import com.hospital.model.RolTipo;

public class DoctorFactory extends UsuarioFactory {

    @Override
    protected RolTipo obtenerRol() {
        return RolTipo.DOCTOR;
    }
}
