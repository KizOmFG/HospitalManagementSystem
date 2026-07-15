package com.hospital.adapter;

import com.hospital.adapter.gateway.MastercardGatewayClient;
import com.hospital.adapter.gateway.PlinApiClient;
import com.hospital.adapter.gateway.VisaGatewayClient;
import com.hospital.adapter.gateway.YapeApiClient;
import com.hospital.model.MetodoPago;

import java.util.EnumMap;
import java.util.Map;

/**
 * Selecciona el {@link PaymentProcessor} (adaptador) adecuado segun el
 * {@link MetodoPago} elegido. Igual que {@code FactoryProvider}, agregar un
 * quinto metodo de pago solo requiere una nueva entrada + un nuevo adaptador,
 * sin modificar {@code PagoServiceImpl} (OCP).
 */
public final class PaymentProcessorFactory {

    private static final Map<MetodoPago, PaymentProcessor> PROCESADORES = new EnumMap<>(MetodoPago.class);

    static {
        PROCESADORES.put(MetodoPago.VISA, new VisaPaymentAdapter(new VisaGatewayClient()));
        PROCESADORES.put(MetodoPago.MASTERCARD, new MastercardPaymentAdapter(new MastercardGatewayClient()));
        PROCESADORES.put(MetodoPago.YAPE, new YapePaymentAdapter(new YapeApiClient()));
        PROCESADORES.put(MetodoPago.PLIN, new PlinPaymentAdapter(new PlinApiClient()));
    }

    private PaymentProcessorFactory() {
    }

    public static PaymentProcessor obtenerProcesador(MetodoPago metodoPago) {
        PaymentProcessor processor = PROCESADORES.get(metodoPago);
        if (processor == null) {
            throw new IllegalArgumentException("No existe un procesador de pago para: " + metodoPago);
        }
        return processor;
    }
}
