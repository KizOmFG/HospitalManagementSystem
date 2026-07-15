package com.hospital.exception;

import com.hospital.model.RolTipo;

public class AuthorizationException extends HospitalException {

    public AuthorizationException(RolTipo requerido) {
        super("Se requiere el rol '" + requerido + "' para realizar esta accion.");
    }
}
