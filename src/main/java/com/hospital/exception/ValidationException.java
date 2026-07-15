package com.hospital.exception;

import java.util.List;

public class ValidationException extends HospitalException {

    private final List<String> errores;

    public ValidationException(String error) {
        super(error);
        this.errores = List.of(error);
    }

    public ValidationException(List<String> errores) {
        super(String.join("; ", errores));
        this.errores = errores;
    }

    public List<String> getErrores() {
        return errores;
    }
}
