package com.hospital.exception;

public class DuplicateEntityException extends HospitalException {

    public DuplicateEntityException(String campo, Object valor) {
        super("Ya existe un registro con " + campo + " = '" + valor + "'.");
    }
}
