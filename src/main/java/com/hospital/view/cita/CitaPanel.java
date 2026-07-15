package com.hospital.view.cita;

import com.hospital.controller.CitaController;
import com.hospital.controller.MedicoController;
import com.hospital.controller.PacienteController;
import com.hospital.exception.HospitalException;
import com.hospital.model.Cita;
import com.hospital.model.Usuario;
import com.hospital.util.AlertUtil;
import com.hospital.util.DateUtil;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.TableModelAdapter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Pantalla de Citas: toda operacion de escritura (registrar, modificar,
 * cancelar) se delega en {@link CitaController}, que a su vez usa
 * {@code CitaFacade} (Facade) para orquestar paciente + medico + validacion
 * de horario + guardado + notificacion (Observer) en un solo paso.
 */
public class CitaPanel extends JPanel {

    private final CitaController citaController;
    private final PacienteController pacienteController;
    private final MedicoController medicoController;
    private final Usuario usuarioActual;

    private final TableModelAdapter<Cita> tableModel;
    private final JTable table;

    public CitaPanel(CitaController citaController, PacienteController pacienteController,
                      MedicoController medicoController, Usuario usuarioActual) {
        super(new BorderLayout(8, 8));
        this.citaController = citaController;
        this.pacienteController = pacienteController;
        this.medicoController = medicoController;
        this.usuarioActual = usuarioActual;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<ColumnConfig<Cita>> columnas = List.of(
                new ColumnConfig<>("Paciente", c -> c.getPaciente().getNombreCompleto()),
                new ColumnConfig<>("Medico", c -> c.getMedico().getNombreCompleto()),
                new ColumnConfig<>("Fecha y hora", c -> DateUtil.formatear(c.getFechaHora())),
                new ColumnConfig<>("Estado", Cita::getEstado),
                new ColumnConfig<>("Motivo", Cita::getMotivo));

        JLabel lblTitulo = new JLabel("Gestion de Citas");
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 16f));
        add(lblTitulo, BorderLayout.NORTH);

        tableModel = new TableModelAdapter<>(columnas);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnNueva = new JButton("Nueva Cita");
        JButton btnModificar = new JButton("Modificar");
        JButton btnCancelar = new JButton("Cancelar Cita");
        JButton btnRefrescar = new JButton("Refrescar");

        btnNueva.addActionListener(e -> registrarCita());
        btnModificar.addActionListener(e -> modificarSeleccionada());
        btnCancelar.addActionListener(e -> cancelarSeleccionada());
        btnRefrescar.addActionListener(e -> refrescar());

        botones.add(btnRefrescar);
        botones.add(btnNueva);
        botones.add(btnModificar);
        botones.add(btnCancelar);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private void refrescar() {
        try {
            tableModel.setData(citaController.listarTodos());
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private Cita seleccionActual() {
        int fila = table.getSelectedRow();
        if (fila < 0) {
            AlertUtil.mostrarInfo(this, "Selecciona una cita de la tabla.");
            return null;
        }
        return tableModel.getRow(fila);
    }

    private void registrarCita() {
        Frame owner = (Frame) SwingUtilities.getWindowAncestor(this);
        try {
            CitaFormDialog dialog = new CitaFormDialog(owner, "Nueva Cita",
                    pacienteController.listarTodos(), medicoController.listarTodos(),
                    null, null, null, null);
            dialog.setVisible(true);
            if (dialog.isConfirmado()) {
                citaController.registrarCita(
                        dialog.getPacienteSeleccionado().getIdPaciente(),
                        dialog.getMedicoSeleccionado().getIdMedico(),
                        dialog.getFechaHoraSeleccionada(),
                        dialog.getMotivo(),
                        usuarioActual.getIdUsuario());
                refrescar();
            }
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private void modificarSeleccionada() {
        Cita seleccionada = seleccionActual();
        if (seleccionada == null) return;
        Frame owner = (Frame) SwingUtilities.getWindowAncestor(this);
        try {
            CitaFormDialog dialog = new CitaFormDialog(owner, "Modificar Cita",
                    pacienteController.listarTodos(), medicoController.listarTodos(),
                    seleccionada.getPaciente(), seleccionada.getMedico(),
                    seleccionada.getFechaHora(), seleccionada.getMotivo());
            dialog.setVisible(true);
            if (dialog.isConfirmado()) {
                citaController.modificarCita(seleccionada.getIdCita(), dialog.getFechaHoraSeleccionada(), dialog.getMotivo());
                refrescar();
            }
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private void cancelarSeleccionada() {
        Cita seleccionada = seleccionActual();
        if (seleccionada == null) return;
        if (AlertUtil.confirmar(this, "¿Cancelar la cita seleccionada?")) {
            try {
                citaController.cancelarCita(seleccionada.getIdCita());
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }
}
