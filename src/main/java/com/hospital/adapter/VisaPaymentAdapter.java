package com.hospital.adapter;

import com.hospital.adapter.gateway.VisaGatewayClient;

import java.math.BigDecimal;

public class VisaPaymentAdapter implements PaymentProcessor {

    private final VisaGatewayClient gateway;

    public VisaPaymentAdapter(VisaGatewayClient gateway) {
        this.gateway = gateway;
    }

    @Override
    public ResultadoPago procesarPago(BigDecimal monto, String referenciaCliente) {
        VisaGatewayClient.VisaChargeResponse respuesta = gateway.chargeCard(monto.doubleValue(), referenciaCliente);
        return new ResultadoPago(respuesta.approved(), respuesta.transactionId(),
                respuesta.approved() ? "Pago Visa aprobado" : "Pago Visa rechazado");
    }
}
