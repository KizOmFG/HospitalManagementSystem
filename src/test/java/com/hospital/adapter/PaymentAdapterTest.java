package com.hospital.adapter;

import com.hospital.adapter.gateway.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

/**
 * Cada adaptador traduce la respuesta de su gateway simulado (con forma
 * propia e incompatible entre si) hacia el mismo {@link ResultadoPago}.
 * Mockear el gateway (adaptee) prueba que el adaptador cumple el contrato
 * de {@link PaymentProcessor} (Target) sin depender de una pasarela real.
 */
@ExtendWith(MockitoExtension.class)
class PaymentAdapterTest {

    @Mock
    private VisaGatewayClient visaGateway;
    @Mock
    private MastercardGatewayClient mastercardGateway;
    @Mock
    private YapeApiClient yapeGateway;
    @Mock
    private PlinApiClient plinGateway;

    @Test
    void visaPaymentAdapter_delegaAlGatewayYMapeaResultado() {
        when(visaGateway.chargeCard(50.0, "PAC-1")).thenReturn(
                new VisaGatewayClient.VisaChargeResponse("VISA-123", true));

        ResultadoPago resultado = new VisaPaymentAdapter(visaGateway).procesarPago(new BigDecimal("50.0"), "PAC-1");

        assertTrue(resultado.exitoso());
        assertEquals("VISA-123", resultado.referenciaTransaccion());
    }

    @Test
    void mastercardPaymentAdapter_convierteMontoACentavosYMapeaEstado() {
        when(mastercardGateway.authorizeAndCapture("PAC-2", 5000L)).thenReturn(
                new MastercardGatewayClient.MastercardResult("MC-999", "OK"));

        ResultadoPago resultado = new MastercardPaymentAdapter(mastercardGateway)
                .procesarPago(new BigDecimal("50.00"), "PAC-2");

        assertTrue(resultado.exitoso());
        assertEquals("MC-999", resultado.referenciaTransaccion());
    }

    @Test
    void yapePaymentAdapter_delegaAlGatewayYMapeaResultado() {
        when(yapeGateway.sendPaymentRequest("PAC-3", 25.0)).thenReturn(
                new YapeApiClient.YapeResponse("YAPE-1", true));

        ResultadoPago resultado = new YapePaymentAdapter(yapeGateway).procesarPago(new BigDecimal("25.0"), "PAC-3");

        assertTrue(resultado.exitoso());
        assertEquals("YAPE-1", resultado.referenciaTransaccion());
    }

    @Test
    void plinPaymentAdapter_pagoRechazado_seMapeaComoNoExitoso() {
        when(plinGateway.pay("PAC-4", 10.0)).thenReturn(new PlinApiClient.PlinResponse("PLIN-0", false));

        ResultadoPago resultado = new PlinPaymentAdapter(plinGateway).procesarPago(new BigDecimal("10.0"), "PAC-4");

        assertTrue(!resultado.exitoso());
    }
}
