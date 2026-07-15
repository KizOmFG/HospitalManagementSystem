package com.hospital.adapter.gateway;

/** Adaptee: simula el SDK propietario de Visa, con su propia forma de request/response. */
public class VisaGatewayClient {

    public VisaChargeResponse chargeCard(double amount, String cardRef) {
        String transactionId = "VISA-" + System.currentTimeMillis();
        return new VisaChargeResponse(transactionId, true);
    }

    public record VisaChargeResponse(String transactionId, boolean approved) {
    }
}
