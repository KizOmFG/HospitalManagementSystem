package com.hospital.view.medico;

import com.hospital.controller.MedicoController;
import com.hospital.exception.HospitalException;
import com.hospital.model.Medico;
import com.hospital.util.AlertUtil;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.TableModelAdapter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MedicoPanel extends JPanel {

    private final MedicoController medicoController;
    private final TableModelAdapter<Medico> tableModel;
    private final JTable table;

    public MedicoPanel(MedicoController medicoController) {
        super(new BorderLayout(8, 8));
        this.medicoController = medicoController;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<ColumnConfig<Medico>> columnas = List.of(
                new ColumnConfig<>("Nombre", Medico::getNombreCompleto),
                new ColumnConfig<>("Colegiatura", Medico::getColegiatura),
                new ColumnConfig<>("Especialidad", Medico::getEspecialidad),
                new ColumnConfig<>("Telefono", Medico::getTelefono),
                new ColumnConfig<>("Horario", m -> m.getHorarioInicio() + " - " + m.getHorarioFin()),
                new ColumnConfig<>("Dias", Medico::getDiasAtencion));

        JLabel lblTitulo = new JLabel("Gestion de Medicos");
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
        JButton btnRefrescar = new JButton("Refrescar");

        btnNuevo.addActionListener(e -> abrirFormulario(new Medico()));
        btnEditar.addActionListener(e -> editarSeleccionado());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnRefrescar.addActionListener(e -> refrescar());

        botones.add(btnRefrescar);
        botones.add(btnNuevo);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private void refrescar() {
        try {
            tableModel.setData(medicoController.listarTodos());
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private Medico seleccionActual() {
        int fila = table.getSelectedRow();
        if (fila < 0) {
            AlertUtil.mostrarInfo(this, "Selecciona un medico de la tabla.");
            return null;
        }
        return tableModel.getRow(fila);
    }

    private void abrirFormulario(Medico medico) {
        Frame owner = (Frame) SwingUtilities.getWindowAncestor(this);
        try {
            MedicoFormDialog dialog = new MedicoFormDialog(owner,
                    medico.getIdMedico() == null ? "Nuevo Medico" : "Editar Medico",
                    medico, medicoController.listarEspecialidades());
            dialog.setVisible(true);
            if (dialog.isConfirmado()) {
                dialog.aplicarA(medico);
                if (medico.getIdMedico() == null) medicoController.crear(medico);
                else medicoController.actualizar(medico.getIdMedico(), medico);
                refrescar();
            }
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private void editarSeleccionado() {
        Medico seleccionado = seleccionActual();
        if (seleccionado != null) abrirFormulario(seleccionado);
    }

    private void eliminarSeleccionado() {
        Medico seleccionado = seleccionActual();
        if (seleccionado == null) return;
        if (AlertUtil.confirmar(this, "¿Eliminar al medico " + seleccionado.getNombreCompleto() + "?")) {
            try {
                medicoController.eliminar(seleccionado.getIdMedico());
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }
}
