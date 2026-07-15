package com.hospital.adapter.gateway;

/** Adaptee: simula el SDK propietario de Mastercard (montos en centavos, status en texto). */
public class MastercardGatewayClient {

    public MastercardResult authorizeAndCapture(String merchantRef, long amountCents) {
        String authCode = "MC-" + System.currentTimeMillis();
        return new MastercardResult(authCode, "OK");
    }

    public record MastercardResult(String authCode, String status) {
    }
}
