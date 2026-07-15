package com.hospital.adapter;

import com.hospital.adapter.gateway.YapeApiClient;

import java.math.BigDecimal;

public class YapePaymentAdapter implements PaymentProcessor {

    private final YapeApiClient gateway;

    public YapePaymentAdapter(YapeApiClient gateway) {
        this.gateway = gateway;
    }

    @Override
    public ResultadoPago procesarPago(BigDecimal monto, String referenciaCliente) {
        YapeApiClient.YapeResponse respuesta = gateway.sendPaymentRequest(referenciaCliente, monto.doubleValue());
        return new ResultadoPago(respuesta.success(), respuesta.operationCode(),
                respuesta.success() ? "Pago Yape aprobado" : "Pago Yape rechazado");
    }
}
