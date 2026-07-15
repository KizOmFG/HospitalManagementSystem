package com.hospital.facade;

import com.hospital.exception.ValidationException;
import com.hospital.interfaces.CitaService;
import com.hospital.interfaces.MedicoService;
import com.hospital.interfaces.PacienteService;
import com.hospital.model.Cita;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;
import com.hospital.observer.CitaSubject;
import com.hospital.observer.TipoEventoCita;

import java.time.LocalDateTime;

/**
 * Patron Facade (Estructural).
 * <p>
 * Problema que resuelve: registrar una cita involucra varios pasos que
 * tocan distintos subsistemas (buscar paciente, buscar medico, validar
 * disponibilidad de horario, persistir la cita, refrescar la agenda del
 * medico y avisar a los interesados). Si {@code CitaController} (o la vista)
 * tuviera que coordinar todo eso directamente contra
 * {@code PacienteService}, {@code MedicoService}, {@code CitaService} y el
 * mecanismo de notificaciones, quedaria fuertemente acoplado a la
 * orquestacion interna del modulo.
 * <p>
 * Solucion: esta fachada expone operaciones simples
 * ({@link #registrarCita}, {@link #modificarCita}, {@link #cancelarCita})
 * que internamente coordinan los subsistemas en el orden correcto. El
 * controlador solo conoce esta fachada (SRP: el controlador se mantiene
 * delgado; DIP: la fachada depende de las interfaces de servicio, no de
 * implementaciones concretas).
 * <p>
 * Nota sobre "actualizar agenda": en este modelo la agenda del medico es
 * simplemente la coleccion de citas asociadas a el, por lo que el paso
 * "guardar" ya deja la agenda actualizada; no existe una tabla de agenda
 * separada.
 */
public class CitaFacade {

    private final PacienteService pacienteService;
    private final MedicoService medicoService;
    private final CitaService citaService;
    private final CitaSubject citaNotificador;

    public CitaFacade(PacienteService pacienteService, MedicoService medicoService, CitaService citaService,
                       CitaSubject citaNotificador) {
        this.pacienteService = pacienteService;
        this.medicoService = medicoService;
        this.citaService = citaService;
        this.citaNotificador = citaNotificador;
    }

    public Cita registrarCita(Integer idPaciente, Integer idMedico, LocalDateTime fechaHora, String motivo,
                              Integer idUsuarioRegistro) {
        Paciente paciente = pacienteService.obtenerPorId(idPaciente);
        Medico medico = medicoService.obtenerPorId(idMedico);

        if (!citaService.estaDisponible(idMedico, fechaHora)) {
            throw new ValidationException("El medico ya tiene una cita programada en ese horario.");
        }

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFechaHora(fechaHora);
        cita.setMotivo(motivo);
        cita.setIdUsuarioRegistro(idUsuarioRegistro);

        Cita citaRegistrada = citaService.crear(cita);
        citaNotificador.notificarObservers(citaRegistrada, TipoEventoCita.NUEVA_CITA);
        return citaRegistrada;
    }

    public Cita modificarCita(Integer idCita, LocalDateTime nuevaFechaHora, String nuevoMotivo) {
        Cita cita = citaService.obtenerPorId(idCita);

        if (!nuevaFechaHora.equals(cita.getFechaHora())
                && !citaService.estaDisponible(cita.getMedico().getIdMedico(), nuevaFechaHora)) {
            throw new ValidationException("El medico ya tiene una cita programada en ese horario.");
        }

        cita.setFechaHora(nuevaFechaHora);
        cita.setMotivo(nuevoMotivo);
        Cita citaActualizada = citaService.actualizar(idCita, cita);
        citaNotificador.notificarObservers(citaActualizada, TipoEventoCita.CITA_MODIFICADA);
        return citaActualizada;
    }

    public Cita cancelarCita(Integer idCita) {
        Cita citaCancelada = citaService.cancelar(idCita);
        citaNotificador.notificarObservers(citaCancelada, TipoEventoCita.CITA_CANCELADA);
        return citaCancelada;
    }
}
