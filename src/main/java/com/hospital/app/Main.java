package com.hospital.app;

import com.hospital.controller.*;
import com.hospital.dao.*;
import com.hospital.exception.HospitalException;
import com.hospital.interfaces.*;
import com.hospital.observer.CitaNotificador;
import com.hospital.observer.DoctorObserver;
import com.hospital.observer.PacienteObserver;
import com.hospital.observer.RecepcionistaObserver;
import com.hospital.facade.CitaFacade;
import com.hospital.service.*;
import com.hospital.singleton.DatabaseConnection;
import com.hospital.strategy.CalculadoraCosto;
import com.hospital.util.notificacion.EmailNotificacionSender;
import com.hospital.util.notificacion.SmsNotificacionSender;
import com.hospital.util.notificacion.WhatsAppNotificacionSender;
import com.hospital.view.login.LoginView;

import javax.swing.*;

/**
 * Composicion manual (sin framework de inyeccion de dependencias): construye
 * DAOs -> Services -> Patrones -> Controllers, en ese orden, y lanza la
 * ventana de login. Todo objeto de una capa recibe sus dependencias por
 * constructor y solo conoce las interfaces de {@code interfaces}
 * (Principio de Inversion de Dependencias).
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::iniciarAplicacion);
    }

    private static void iniciarAplicacion() {
        try {
            DatabaseConnection.getInstance().getConnection();

            // --- DAO (Repository) ---
            UsuarioRepository usuarioRepository = new UsuarioDAOImpl();
            EspecialidadRepository especialidadRepository = new EspecialidadDAOImpl();
            MedicoRepository medicoRepository = new MedicoDAOImpl();
            PacienteRepository pacienteRepository = new PacienteDAOImpl();
            CitaRepository citaRepository = new CitaDAOImpl(pacienteRepository, medicoRepository);
            HistoriaClinicaRepository historiaClinicaRepository = new HistoriaClinicaDAOImpl(citaRepository);
            MedicamentoRepository medicamentoRepository = new MedicamentoDAOImpl();
            PagoRepository pagoRepository = new PagoDAOImpl(pacienteRepository);
            AuditoriaRepository auditoriaRepository = new AuditoriaDAOImpl();
            ReporteRepository reporteRepository = new ReporteDAOImpl();

            // --- Service (logica de negocio) ---
            PacienteService pacienteService = new PacienteServiceImpl(pacienteRepository);
            MedicoService medicoService = new MedicoServiceImpl(medicoRepository);
            EspecialidadService especialidadService = new EspecialidadServiceImpl(especialidadRepository);
            CitaService citaService = new CitaServiceImpl(citaRepository);
            HistoriaClinicaService historiaClinicaService = new HistoriaClinicaServiceImpl(historiaClinicaRepository);
            MedicamentoService medicamentoService = new MedicamentoServiceImpl(medicamentoRepository);
            PagoService pagoService = new PagoServiceImpl(pagoRepository, new CalculadoraCosto());
            AuditoriaService auditoriaService = new AuditoriaServiceImpl(auditoriaRepository);
            UsuarioService usuarioService = new UsuarioServiceImpl(usuarioRepository, auditoriaService);
            ReporteService reporteService = new ReporteServiceImpl(pacienteRepository, medicoRepository, citaRepository, reporteRepository);

            // --- Observer: suscriptores de eventos de Cita ---
            CitaNotificador citaNotificador = new CitaNotificador();
            citaNotificador.suscribir(new PacienteObserver(new EmailNotificacionSender()));
            citaNotificador.suscribir(new DoctorObserver(new SmsNotificacionSender()));
            citaNotificador.suscribir(new RecepcionistaObserver(new WhatsAppNotificacionSender()));

            // --- Facade: orquesta el registro/modificacion/cancelacion de citas ---
            CitaFacade citaFacade = new CitaFacade(pacienteService, medicoService, citaService, citaNotificador);

            // --- Controller (glue Swing <-> Service/Facade) ---
            AppContext ctx = new AppContext(
                    new LoginController(usuarioService),
                    new PacienteController(pacienteService),
                    new MedicoController(medicoService, especialidadService),
                    new EspecialidadController(especialidadService),
                    new CitaController(citaFacade, citaService),
                    new HistoriaClinicaController(historiaClinicaService),
                    new MedicamentoController(medicamentoService),
                    new PagoController(pagoService),
                    new ReporteController(reporteService));

            new LoginView(ctx).setVisible(true);
        } catch (HospitalException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error al iniciar la aplicacion",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
