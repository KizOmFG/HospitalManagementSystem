package com.hospital.adapter;

/**
 * Resultado unificado de cualquier pasarela de pago, independiente de la
 * forma en que cada SDK externo (Visa/Mastercard/Yape/Plin) exprese su
 * propia respuesta.
 */
public record ResultadoPago(boolean exitoso, String referenciaTransaccion, String mensaje) {
}
