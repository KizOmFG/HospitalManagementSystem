package com.hospital.view.paciente;

import com.hospital.model.Paciente;
import com.hospital.model.TipoSeguro;
import com.hospital.util.AlertUtil;
import com.hospital.util.ValidationUtil;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PacienteFormDialog extends JDialog {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final JTextField txtDni = new JTextField(15);
    private final JTextField txtNombre = new JTextField(15);
    private final JTextField txtApellido = new JTextField(15);
    private final JTextField txtFechaNacimiento = new JTextField(15);
    private final JTextField txtTelefono = new JTextField(15);
    private final JTextField txtDireccion = new JTextField(15);
    private final JTextField txtEmail = new JTextField(15);
    private final JComboBox<TipoSeguro> cmbTipoSeguro = new JComboBox<>(TipoSeguro.values());

    private boolean confirmado = false;

    public PacienteFormDialog(Frame owner, String titulo, Paciente paciente) {
        super(owner, titulo, true);
        construirUI();
        cargarDatos(paciente);
    }

    private void construirUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] etiquetas = {"DNI:", "Nombre:", "Apellido:", "Fecha nacimiento (yyyy-MM-dd):", "Telefono:", "Direccion:", "Email:", "Tipo de seguro:"};
        JComponent[] campos = {txtDni, txtNombre, txtApellido, txtFechaNacimiento, txtTelefono, txtDireccion, txtEmail, cmbTipoSeguro};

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

    private void cargarDatos(Paciente paciente) {
        if (paciente.getDni() != null) txtDni.setText(paciente.getDni());
        if (paciente.getNombre() != null) txtNombre.setText(paciente.getNombre());
        if (paciente.getApellido() != null) txtApellido.setText(paciente.getApellido());
        if (paciente.getFechaNacimiento() != null) txtFechaNacimiento.setText(paciente.getFechaNacimiento().format(FORMATO_FECHA));
        if (paciente.getTelefono() != null) txtTelefono.setText(paciente.getTelefono());
        if (paciente.getDireccion() != null) txtDireccion.setText(paciente.getDireccion());
        if (paciente.getEmail() != null) txtEmail.setText(paciente.getEmail());
        cmbTipoSeguro.setSelectedItem(paciente.getTipoSeguro() == null ? TipoSeguro.PARTICULAR : paciente.getTipoSeguro());
    }

    private boolean validarFormulario() {
        if (!ValidationUtil.esDniValido(txtDni.getText().trim())) {
            AlertUtil.mostrarError(this, "El DNI debe tener exactamente 8 digitos.");
            return false;
        }
        if (ValidationUtil.esVacio(txtNombre.getText()) || ValidationUtil.esVacio(txtApellido.getText())) {
            AlertUtil.mostrarError(this, "Nombre y apellido son obligatorios.");
            return false;
        }
        if (!txtFechaNacimiento.getText().isBlank()) {
            try {
                LocalDate.parse(txtFechaNacimiento.getText().trim(), FORMATO_FECHA);
            } catch (Exception e) {
                AlertUtil.mostrarError(this, "La fecha de nacimiento debe tener el formato yyyy-MM-dd.");
                return false;
            }
        }
        if (!txtEmail.getText().isBlank() && !ValidationUtil.esEmailValido(txtEmail.getText().trim())) {
            AlertUtil.mostrarError(this, "El email no tiene un formato valido.");
            return false;
        }
        return true;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public void aplicarA(Paciente paciente) {
        paciente.setDni(txtDni.getText().trim());
        paciente.setNombre(txtNombre.getText().trim());
        paciente.setApellido(txtApellido.getText().trim());
        paciente.setFechaNacimiento(txtFechaNacimiento.getText().isBlank() ? null
                : LocalDate.parse(txtFechaNacimiento.getText().trim(), FORMATO_FECHA));
        paciente.setTelefono(txtTelefono.getText().trim());
        paciente.setDireccion(txtDireccion.getText().trim());
        paciente.setEmail(txtEmail.getText().trim());
        paciente.setTipoSeguro((TipoSeguro) cmbTipoSeguro.getSelectedItem());
    }
}
