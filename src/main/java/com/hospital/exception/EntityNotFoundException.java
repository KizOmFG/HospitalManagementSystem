package com.hospital.exception;

public class EntityNotFoundException extends HospitalException {

    public EntityNotFoundException(String entidad, Object id) {
        super(entidad + " con id '" + id + "' no fue encontrado(a).");
    }
}
