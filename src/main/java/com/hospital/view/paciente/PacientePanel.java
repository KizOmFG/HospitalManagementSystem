package com.hospital.view.paciente;

import com.hospital.controller.HistoriaClinicaController;
import com.hospital.controller.PacienteController;
import com.hospital.exception.HospitalException;
import com.hospital.model.Paciente;
import com.hospital.util.AlertUtil;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.TableModelAdapter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PacientePanel extends JPanel {

    private final PacienteController pacienteController;
    private final HistoriaClinicaController historiaClinicaController;

    private final TableModelAdapter<Paciente> tableModel;
    private final JTable table;

    public PacientePanel(PacienteController pacienteController, HistoriaClinicaController historiaClinicaController) {
        super(new BorderLayout(8, 8));
        this.pacienteController = pacienteController;
        this.historiaClinicaController = historiaClinicaController;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<ColumnConfig<Paciente>> columnas = List.of(
                new ColumnConfig<>("DNI", Paciente::getDni),
                new ColumnConfig<>("Nombre", Paciente::getNombreCompleto),
                new ColumnConfig<>("Telefono", Paciente::getTelefono),
                new ColumnConfig<>("Email", Paciente::getEmail),
                new ColumnConfig<>("Tipo de seguro", Paciente::getTipoSeguro));

        JLabel lblTitulo = new JLabel("Gestion de Pacientes");
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 16f));
        add(lblTitulo, BorderLayout.NORTH);

        tableModel = new TableModelAdapter<>(columnas);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnHistoria = new JButton("Ver Historia Clinica");
        JButton btnRefrescar = new JButton("Refrescar");

        btnNuevo.addActionListener(e -> abrirFormulario(new Paciente()));
        btnEditar.addActionListener(e -> editarSeleccionado());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnHistoria.addActionListener(e -> verHistoriaSeleccionado());
        btnRefrescar.addActionListener(e -> refrescar());

        botones.add(btnRefrescar);
        botones.add(btnHistoria);
        botones.add(btnNuevo);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private void refrescar() {
        try {
            tableModel.setData(pacienteController.listarTodos());
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private Paciente seleccionActual() {
        int fila = table.getSelectedRow();
        if (fila < 0) {
            AlertUtil.mostrarInfo(this, "Selecciona un paciente de la tabla.");
            return null;
        }
        return tableModel.getRow(fila);
    }

    private void abrirFormulario(Paciente paciente) {
        Frame owner = (Frame) SwingUtilities.getWindowAncestor(this);
        PacienteFormDialog dialog = new PacienteFormDialog(owner,
                paciente.getIdPaciente() == null ? "Nuevo Paciente" : "Editar Paciente", paciente);
        dialog.setVisible(true);
        if (dialog.isConfirmado()) {
            dialog.aplicarA(paciente);
            try {
                if (paciente.getIdPaciente() == null) pacienteController.crear(paciente);
                else pacienteController.actualizar(paciente.getIdPaciente(), paciente);
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }

    private void editarSeleccionado() {
        Paciente seleccionado = seleccionActual();
        if (seleccionado != null) abrirFormulario(seleccionado);
    }

    private void eliminarSeleccionado() {
        Paciente seleccionado = seleccionActual();
        if (seleccionado == null) return;
        if (AlertUtil.confirmar(this, "¿Eliminar al paciente " + seleccionado.getNombreCompleto() + "?")) {
            try {
                pacienteController.eliminar(seleccionado.getIdPaciente());
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }

    private void verHistoriaSeleccionado() {
        Paciente seleccionado = seleccionActual();
        if (seleccionado == null) return;
        Frame owner = (Frame) SwingUtilities.getWindowAncestor(this);
        new HistoriaClinicaDialog(owner, historiaClinicaController, seleccionado).setVisible(true);
    }
}
