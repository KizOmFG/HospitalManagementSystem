package com.hospital.factory;

import com.hospital.model.RolTipo;

public class RecepcionistaFactory extends UsuarioFactory {

    @Override
    protected RolTipo obtenerRol() {
        return RolTipo.RECEPCIONISTA;
    }
}
