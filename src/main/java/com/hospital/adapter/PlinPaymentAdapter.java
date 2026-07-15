package com.hospital.adapter;

import com.hospital.adapter.gateway.PlinApiClient;

import java.math.BigDecimal;

public class PlinPaymentAdapter implements PaymentProcessor {

    private final PlinApiClient gateway;

    public PlinPaymentAdapter(PlinApiClient gateway) {
        this.gateway = gateway;
    }

    @Override
    public ResultadoPago procesarPago(BigDecimal monto, String referenciaCliente) {
        PlinApiClient.PlinResponse respuesta = gateway.pay(referenciaCliente, monto.doubleValue());
        return new ResultadoPago(respuesta.ok(), respuesta.code(),
                respuesta.ok() ? "Pago Plin aprobado" : "Pago Plin rechazado");
    }
}
