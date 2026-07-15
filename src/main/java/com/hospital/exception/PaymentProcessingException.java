package com.hospital.exception;

import com.hospital.model.MetodoPago;

public class PaymentProcessingException extends HospitalException {

    public PaymentProcessingException(MetodoPago metodo, String causa) {
        super("No se pudo procesar el pago con " + metodo + ": " + causa);
    }
}
