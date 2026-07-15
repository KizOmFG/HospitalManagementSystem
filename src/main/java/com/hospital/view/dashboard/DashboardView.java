package com.hospital.view.dashboard;

import com.hospital.app.AppContext;
import com.hospital.model.Usuario;
import com.hospital.util.Constants;
import com.hospital.view.cita.CitaPanel;
import com.hospital.view.especialidad.EspecialidadPanel;
import com.hospital.view.farmacia.MedicamentoPanel;
import com.hospital.view.login.LoginView;
import com.hospital.view.medico.MedicoPanel;
import com.hospital.view.paciente.PacientePanel;
import com.hospital.view.pago.PagoPanel;
import com.hospital.view.reporte.ReporteIngresosPanel;
import com.hospital.view.reporte.ReportePacientesPanel;
import com.hospital.view.reporte.ReporteMedicosPanel;
import com.hospital.view.reporte.ReporteCitasPanel;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal tras el login. Usa CardLayout para alternar entre los
 * paneles de cada modulo sin abrir una ventana nueva por cada uno.
 */
public class DashboardView extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contenido = new JPanel(cardLayout);

    public DashboardView(AppContext ctx, Usuario usuarioActual) {
        super(Constants.APP_TITLE + " - " + usuarioActual.getNombreCompleto() + " (" + usuarioActual.getRol() + ")");
        construirUI(ctx, usuarioActual);
    }

    private void construirUI(AppContext ctx, Usuario usuarioActual) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        contenido.add(new PacientePanel(ctx.pacienteController(), ctx.historiaClinicaController()), "PACIENTES");
        contenido.add(new MedicoPanel(ctx.medicoController()), "MEDICOS");
        contenido.add(new EspecialidadPanel(ctx.especialidadController()), "ESPECIALIDADES");
        contenido.add(new CitaPanel(ctx.citaController(), ctx.pacienteController(), ctx.medicoController(), usuarioActual), "CITAS");
        contenido.add(new MedicamentoPanel(ctx.medicamentoController()), "FARMACIA");
        contenido.add(new PagoPanel(ctx.pagoController(), ctx.pacienteController()), "PAGOS");
        contenido.add(new ReportePacientesPanel(ctx.reporteController()), "REP_PACIENTES");
        contenido.add(new ReporteMedicosPanel(ctx.reporteController()), "REP_MEDICOS");
        contenido.add(new ReporteCitasPanel(ctx.reporteController()), "REP_CITAS");
        contenido.add(new ReporteIngresosPanel(ctx.reporteController()), "REP_INGRESOS");

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        menu.setBackground(Constants.COLOR_SECUNDARIO);
        menu.setPreferredSize(new Dimension(200, 0));

        JLabel lblUsuario = new JLabel("<html><b>" + usuarioActual.getNombreCompleto() + "</b><br>" + usuarioActual.getRol() + "</html>");
        lblUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblUsuario.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        menu.add(lblUsuario);

        agregarBotonMenu(menu, "Pacientes", "PACIENTES");
        agregarBotonMenu(menu, "Medicos", "MEDICOS");
        agregarBotonMenu(menu, "Especialidades", "ESPECIALIDADES");
        agregarBotonMenu(menu, "Citas", "CITAS");
        agregarBotonMenu(menu, "Farmacia", "FARMACIA");
        agregarBotonMenu(menu, "Pagos", "PAGOS");
        agregarBotonMenu(menu, "Reporte Pacientes", "REP_PACIENTES");
        agregarBotonMenu(menu, "Reporte Medicos", "REP_MEDICOS");
        agregarBotonMenu(menu, "Reporte Citas", "REP_CITAS");
        agregarBotonMenu(menu, "Reporte Ingresos", "REP_INGRESOS");

        menu.add(Box.createVerticalGlue());
        JButton btnCerrarSesion = new JButton("Cerrar Sesion");
        btnCerrarSesion.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCerrarSesion.addActionListener(e -> {
            new LoginView(ctx).setVisible(true);
            dispose();
        });
        menu.add(btnCerrarSesion);

        setLayout(new BorderLayout());
        add(menu, BorderLayout.WEST);
        add(contenido, BorderLayout.CENTER);
    }

    private void agregarBotonMenu(JPanel menu, String texto, String card) {
        JButton boton = new JButton(texto);
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setMaximumSize(new Dimension(180, 30));
        boton.addActionListener(e -> cardLayout.show(contenido, card));
        menu.add(boton);
        menu.add(Box.createVerticalStrut(6));
    }
}
