package com.hospital.adapter;

import java.math.BigDecimal;

/**
 * Patron Adapter (Estructural) - Interfaz objetivo (Target).
 * <p>
 * Problema que resuelve: el hospital debe aceptar pagos de Visa, Mastercard,
 * Yape y Plin, pero cada una de esas pasarelas (simuladas en
 * {@code adapter.gateway}) expone una API distinta e incompatible entre si
 * (nombres de metodo, tipos de parametro y formas de respuesta diferentes).
 * <p>
 * Solucion: {@code PagoServiceImpl} solo conoce esta interfaz uniforme; cada
 * adaptador concreto (p.ej. {@link VisaPaymentAdapter}) traduce las llamadas
 * de este contrato hacia el SDK especifico que envuelve. Los 4 adaptadores
 * son intercambiables entre si sin que el codigo cliente lo note (Principio
 * de Sustitucion de Liskov - LSP).
 */
public interface PaymentProcessor {
    ResultadoPago procesarPago(BigDecimal monto, String referenciaCliente);
}
