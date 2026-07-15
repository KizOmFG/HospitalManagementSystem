package com.hospital.service;

import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.PagoRepository;
import com.hospital.model.*;
import com.hospital.strategy.CalculadoraCosto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * PagoServiceImpl combina el patron Strategy (CalculadoraCosto, real y
 * deterministico segun TipoSeguro) con el patron Adapter
 * (PaymentProcessorFactory, resuelto internamente segun MetodoPago). El
 * repositorio se mockea para verificar que solo se persiste el pago con el
 * monto final ya calculado.
 */
@ExtendWith(MockitoExtension.class)
class PagoServiceTest {

    @Mock
    private PagoRepository pagoRepository;

    private PagoServiceImpl pagoService;

    @BeforeEach
    void setUp() {
        pagoService = new PagoServiceImpl(pagoRepository, new CalculadoraCosto());
    }

    private Pago pagoSolicitado(TipoSeguro tipoSeguro, MetodoPago metodoPago, String montoBase) {
        Paciente paciente = new Paciente();
        paciente.setIdPaciente(1);
        Pago pago = new Pago();
        pago.setPaciente(paciente);
        pago.setMonto(new BigDecimal(montoBase));
        pago.setMetodoPago(metodoPago);
        pago.setTipoSeguroAplicado(tipoSeguro);
        return pago;
    }

    @Test
    void registrarPago_essaludConVisa_calculaCopagoYGuardaConEstadoPagado() {
        when(pagoRepository.save(any(Pago.class))).thenAnswer(inv -> inv.getArgument(0));

        Pago resultado = pagoService.registrarPago(pagoSolicitado(TipoSeguro.ESSALUD, MetodoPago.VISA, "100.00"));

        assertEquals(0, new BigDecimal("20.00").compareTo(resultado.getMonto()));
        assertEquals(EstadoPago.PAGADO, resultado.getEstado());
        assertNotNull(resultado.getReferenciaTransaccion());

        ArgumentCaptor<Pago> captor = ArgumentCaptor.forClass(Pago.class);
        verify(pagoRepository).save(captor.capture());
        assertEquals(0, new BigDecimal("20.00").compareTo(captor.getValue().getMonto()));
    }

    @Test
    void registrarPago_sisConYape_costoFinalEsCero() {
        when(pagoRepository.save(any(Pago.class))).thenAnswer(inv -> inv.getArgument(0));

        Pago resultado = pagoService.registrarPago(pagoSolicitado(TipoSeguro.SIS, MetodoPago.YAPE, "80.00"));

        assertEquals(0, BigDecimal.ZERO.compareTo(resultado.getMonto()));
    }

    @Test
    void registrarPago_sinPaciente_lanzaValidationExceptionYNoGuarda() {
        Pago pago = pagoSolicitado(TipoSeguro.PARTICULAR, MetodoPago.PLIN, "30.00");
        pago.setPaciente(null);

        assertThrows(ValidationException.class, () -> pagoService.registrarPago(pago));
        verify(pagoRepository, never()).save(any());
    }

    @Test
    void obtenerPorId_noExiste_lanzaEntityNotFoundException() {
        when(pagoRepository.findById(5)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> pagoService.obtenerPorId(5));
    }
}
