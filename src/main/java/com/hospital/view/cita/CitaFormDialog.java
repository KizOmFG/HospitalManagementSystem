package com.hospital.view.cita;

import com.hospital.model.Cita;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;
import com.hospital.util.AlertUtil;
import com.hospital.util.ValidationUtil;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CitaFormDialog extends JDialog {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final JComboBox<Paciente> cmbPaciente;
    private final JComboBox<Medico> cmbMedico;
    private final JTextField txtFechaHora = new JTextField(18);
    private final JTextField txtMotivo = new JTextField(18);

    private boolean confirmado = false;

    public CitaFormDialog(Frame owner, String titulo, List<Paciente> pacientes, List<Medico> medicos,
                           Paciente pacienteActual, Medico medicoActual, LocalDateTime fechaActual, String motivoActual) {
        super(owner, titulo, true);
        cmbPaciente = new JComboBox<>(pacientes.toArray(new Paciente[0]));
        cmbMedico = new JComboBox<>(medicos.toArray(new Medico[0]));
        construirUI();
        if (pacienteActual != null) cmbPaciente.setSelectedItem(pacienteActual);
        if (medicoActual != null) cmbMedico.setSelectedItem(medicoActual);
        if (fechaActual != null) txtFechaHora.setText(fechaActual.format(FORMATO));
        if (motivoActual != null) txtMotivo.setText(motivoActual);
    }

    private void construirUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] etiquetas = {"Paciente:", "Medico:", "Fecha y hora (yyyy-MM-dd HH:mm):", "Motivo:"};
        JComponent[] campos = {cmbPaciente, cmbMedico, txtFechaHora, txtMotivo};

        for (int i = 0; i < etiquetas.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            panel.add(new JLabel(etiquetas[i]), gbc);
            gbc.gridx = 1;
            panel.add(campos[i], gbc);
        }

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> { if (validarFormulario()) { confirmado = true; dispose(); } });
        btnCancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnGuardar);
        botones.add(btnCancelar);

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(getOwner());
    }

    private boolean validarFormulario() {
        if (cmbPaciente.getSelectedItem() == null || cmbMedico.getSelectedItem() == null) {
            AlertUtil.mostrarError(this, "Debes seleccionar paciente y medico.");
            return false;
        }
        if (ValidationUtil.esVacio(txtMotivo.getText())) {
            AlertUtil.mostrarError(this, "El motivo de la cita es obligatorio.");
            return false;
        }
        try {
            LocalDateTime.parse(txtFechaHora.getText().trim(), FORMATO);
        } catch (Exception e) {
            AlertUtil.mostrarError(this, "La fecha y hora deben tener el formato yyyy-MM-dd HH:mm.");
            return false;
        }
        return true;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public Paciente getPacienteSeleccionado() {
        return (Paciente) cmbPaciente.getSelectedItem();
    }

    public Medico getMedicoSeleccionado() {
        return (Medico) cmbMedico.getSelectedItem();
    }

    public LocalDateTime getFechaHoraSeleccionada() {
        return LocalDateTime.parse(txtFechaHora.getText().trim(), FORMATO);
    }

    public String getMotivo() {
        return txtMotivo.getText().trim();
    }
}
