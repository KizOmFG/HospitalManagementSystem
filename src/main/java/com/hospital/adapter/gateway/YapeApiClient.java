package com.hospital.adapter.gateway;

/** Adaptee: simula la API de Yape (identifica al cliente por numero de celular). */
public class YapeApiClient {

    public YapeResponse sendPaymentRequest(String phoneNumber, double soles) {
        String operationCode = "YAPE-" + System.currentTimeMillis();
        return new YapeResponse(operationCode, true);
    }

    public record YapeResponse(String operationCode, boolean success) {
    }
}
