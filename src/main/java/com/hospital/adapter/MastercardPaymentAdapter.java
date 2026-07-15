package com.hospital.adapter;

import com.hospital.adapter.gateway.MastercardGatewayClient;

import java.math.BigDecimal;

public class MastercardPaymentAdapter implements PaymentProcessor {

    private final MastercardGatewayClient gateway;

    public MastercardPaymentAdapter(MastercardGatewayClient gateway) {
        this.gateway = gateway;
    }

    @Override
    public ResultadoPago procesarPago(BigDecimal monto, String referenciaCliente) {
        long centavos = monto.movePointRight(2).longValueExact();
        MastercardGatewayClient.MastercardResult resultado = gateway.authorizeAndCapture(referenciaCliente, centavos);
        boolean exitoso = "OK".equals(resultado.status());
        return new ResultadoPago(exitoso, resultado.authCode(),
                exitoso ? "Pago Mastercard aprobado" : "Pago Mastercard rechazado");
    }
}
