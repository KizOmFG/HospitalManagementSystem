package com.hospital.adapter.gateway;

/** Adaptee: simula la API de Plin (identifica al cliente por alias). */
public class PlinApiClient {

    public PlinResponse pay(String alias, double monto) {
        String code = "PLIN-" + System.currentTimeMillis();
        return new PlinResponse(code, true);
    }

    public record PlinResponse(String code, boolean ok) {
    }
}
