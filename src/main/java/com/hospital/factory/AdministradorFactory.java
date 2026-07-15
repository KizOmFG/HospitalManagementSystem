package com.hospital.factory;

import com.hospital.model.RolTipo;

public class AdministradorFactory extends UsuarioFactory {

    @Override
    protected RolTipo obtenerRol() {
        return RolTipo.ADMINISTRADOR;
    }
}
