package com.hospital.facade;

import com.hospital.exception.ValidationException;
import com.hospital.interfaces.CitaService;
import com.hospital.interfaces.MedicoService;
import com.hospital.interfaces.PacienteService;
import com.hospital.model.*;
import com.hospital.observer.CitaSubject;
import com.hospital.observer.TipoEventoCita;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Verifica que CitaFacade orquesta correctamente el flujo
 * buscar paciente -> buscar medico -> validar horario -> guardar -> notificar,
 * usando dobles de prueba para cada servicio y para el Subject de Observer.
 */
@ExtendWith(MockitoExtension.class)
class CitaFacadeTest {

    @Mock
    private PacienteService pacienteService;
    @Mock
    private MedicoService medicoService;
    @Mock
    private CitaService citaService;
    @Mock
    private CitaSubject citaNotificador;

    private CitaFacade citaFacade;

    private Paciente paciente;
    private Medico medico;
    private LocalDateTime fechaHora;

    @BeforeEach
    void setUp() {
        citaFacade = new CitaFacade(pacienteService, medicoService, citaService, citaNotificador);
        paciente = new Paciente();
        paciente.setIdPaciente(1);
        medico = new Medico();
        medico.setIdMedico(10);
        fechaHora = LocalDateTime.now().plusDays(1);
    }

    @Test
    void registrarCita_horarioDisponible_ejecutaFlujoCompletoYNotifica() {
        when(pacienteService.obtenerPorId(1)).thenReturn(paciente);
        when(medicoService.obtenerPorId(10)).thenReturn(medico);
        when(citaService.estaDisponible(10, fechaHora)).thenReturn(true);
        when(citaService.crear(any(Cita.class))).thenAnswer(invocacion -> {
            Cita c = invocacion.getArgument(0);
            c.setIdCita(100);
            return c;
        });

        Cita resultado = citaFacade.registrarCita(1, 10, fechaHora, "Control", 5);

        assertEquals(100, resultado.getIdCita());
        InOrder orden = inOrder(pacienteService, medicoService, citaService, citaNotificador);
        orden.verify(pacienteService).obtenerPorId(1);
        orden.verify(medicoService).obtenerPorId(10);
        orden.verify(citaService).estaDisponible(10, fechaHora);
        orden.verify(citaService).crear(any(Cita.class));
        orden.verify(citaNotificador).notificarObservers(resultado, TipoEventoCita.NUEVA_CITA);
    }

    @Test
    void registrarCita_horarioOcupado_lanzaValidationExceptionYNoGuarda() {
        when(pacienteService.obtenerPorId(1)).thenReturn(paciente);
        when(medicoService.obtenerPorId(10)).thenReturn(medico);
        when(citaService.estaDisponible(10, fechaHora)).thenReturn(false);

        assertThrows(ValidationException.class,
                () -> citaFacade.registrarCita(1, 10, fechaHora, "Control", 5));

        verify(citaService, never()).crear(any());
        verify(citaNotificador, never()).notificarObservers(any(), any());
    }

    @Test
    void cancelarCita_notificaEventoCancelacion() {
        Cita citaCancelada = new Cita();
        citaCancelada.setIdCita(100);
        citaCancelada.setEstado(EstadoCita.CANCELADA);
        when(citaService.cancelar(100)).thenReturn(citaCancelada);

        Cita resultado = citaFacade.cancelarCita(100);

        assertEquals(EstadoCita.CANCELADA, resultado.getEstado());
        verify(citaNotificador).notificarObservers(citaCancelada, TipoEventoCita.CITA_CANCELADA);
    }

    @Test
    void registrarCita_pasaLosDatosCorrectosACitaService() {
        when(pacienteService.obtenerPorId(1)).thenReturn(paciente);
        when(medicoService.obtenerPorId(10)).thenReturn(medico);
        when(citaService.estaDisponible(10, fechaHora)).thenReturn(true);
        ArgumentCaptor<Cita> captor = ArgumentCaptor.forClass(Cita.class);
        when(citaService.crear(captor.capture())).thenAnswer(inv -> inv.getArgument(0));

        citaFacade.registrarCita(1, 10, fechaHora, "Dolor de cabeza", 5);

        Cita citaCapturada = captor.getValue();
        assertEquals(paciente, citaCapturada.getPaciente());
        assertEquals(medico, citaCapturada.getMedico());
        assertEquals("Dolor de cabeza", citaCapturada.getMotivo());
        assertEquals(5, citaCapturada.getIdUsuarioRegistro());
    }
}
