package com.hospital.service;

import com.hospital.exception.DuplicateEntityException;
import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.PacienteRepository;
import com.hospital.model.Paciente;
import com.hospital.model.TipoSeguro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * El repositorio se mockea (no se usa una implementacion JDBC concreta):
 * esta es la evidencia de que PacienteServiceImpl depende de la interfaz
 * PacienteRepository y no de un DAO especifico (Principio de Inversion de
 * Dependencias - DIP).
 */
@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    private PacienteServiceImpl pacienteService;

    @BeforeEach
    void setUp() {
        pacienteService = new PacienteServiceImpl(pacienteRepository);
    }

    private Paciente pacienteValido() {
        Paciente p = new Paciente();
        p.setDni("12345678");
        p.setNombre("Juan");
        p.setApellido("Perez");
        p.setTipoSeguro(TipoSeguro.PARTICULAR);
        return p;
    }

    @Test
    void crearPaciente_datosValidos_seGuardaCorrectamente() {
        Paciente paciente = pacienteValido();
        when(pacienteRepository.findByDni("12345678")).thenReturn(Optional.empty());
        when(pacienteRepository.save(paciente)).thenReturn(paciente);

        Paciente resultado = pacienteService.crear(paciente);

        assertEquals(paciente, resultado);
        verify(pacienteRepository).save(paciente);
    }

    @Test
    void crearPaciente_dniDuplicado_lanzaDuplicateEntityException() {
        Paciente paciente = pacienteValido();
        when(pacienteRepository.findByDni("12345678")).thenReturn(Optional.of(pacienteValido()));

        assertThrows(DuplicateEntityException.class, () -> pacienteService.crear(paciente));
        verify(pacienteRepository, never()).save(any());
    }

    @Test
    void crearPaciente_dniInvalido_lanzaValidationException() {
        Paciente paciente = pacienteValido();
        paciente.setDni("abc");

        assertThrows(ValidationException.class, () -> pacienteService.crear(paciente));
        verifyNoInteractions(pacienteRepository);
    }

    @Test
    void obtenerPorId_noExiste_lanzaEntityNotFoundException() {
        when(pacienteRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> pacienteService.obtenerPorId(99));
    }

    @Test
    void eliminarPaciente_existente_invocaRepository() {
        Paciente paciente = pacienteValido();
        paciente.setIdPaciente(1);
        when(pacienteRepository.findById(1)).thenReturn(Optional.of(paciente));

        pacienteService.eliminar(1);

        verify(pacienteRepository).deleteById(1);
    }
}
