package com.hospital.exception;

/**
 * Raiz de la jerarquia de excepciones del sistema. No verificada (unchecked)
 * para que los manejadores de eventos de Swing no requieran declarar throws
 * en cada callback; los controladores la capturan en el limite con la vista.
 */
public class HospitalException extends RuntimeException {

    public HospitalException(String message) {
        super(message);
    }

    public HospitalException(String message, Throwable cause) {
        super(message, cause);
    }
}
