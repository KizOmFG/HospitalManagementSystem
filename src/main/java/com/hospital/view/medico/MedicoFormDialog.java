package com.hospital.view.medico;

import com.hospital.model.Especialidad;
import com.hospital.model.Medico;
import com.hospital.util.AlertUtil;
import com.hospital.util.ValidationUtil;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MedicoFormDialog extends JDialog {

    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private final JTextField txtNombre = new JTextField(15);
    private final JTextField txtApellido = new JTextField(15);
    private final JTextField txtColegiatura = new JTextField(15);
    private final JTextField txtTelefono = new JTextField(15);
    private final JTextField txtHorarioInicio = new JTextField(15);
    private final JTextField txtHorarioFin = new JTextField(15);
    private final JTextField txtDiasAtencion = new JTextField(15);
    private final JComboBox<Especialidad> cmbEspecialidad;

    private boolean confirmado = false;

    public MedicoFormDialog(Frame owner, String titulo, Medico medico, List<Especialidad> especialidades) {
        super(owner, titulo, true);
        cmbEspecialidad = new JComboBox<>(especialidades.toArray(new Especialidad[0]));
        construirUI();
        cargarDatos(medico);
    }

    private void construirUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] etiquetas = {"Nombre:", "Apellido:", "Colegiatura:", "Telefono:", "Especialidad:",
                "Horario inicio (HH:mm):", "Horario fin (HH:mm):", "Dias atencion (LUN,MAR,...):"};
        JComponent[] campos = {txtNombre, txtApellido, txtColegiatura, txtTelefono, cmbEspecialidad,
                txtHorarioInicio, txtHorarioFin, txtDiasAtencion};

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

    private void cargarDatos(Medico medico) {
        if (medico.getNombre() != null) txtNombre.setText(medico.getNombre());
        if (medico.getApellido() != null) txtApellido.setText(medico.getApellido());
        if (medico.getColegiatura() != null) txtColegiatura.setText(medico.getColegiatura());
        if (medico.getTelefono() != null) txtTelefono.setText(medico.getTelefono());
        txtHorarioInicio.setText((medico.getHorarioInicio() == null ? LocalTime.of(8, 0) : medico.getHorarioInicio()).format(FORMATO_HORA));
        txtHorarioFin.setText((medico.getHorarioFin() == null ? LocalTime.of(17, 0) : medico.getHorarioFin()).format(FORMATO_HORA));
        txtDiasAtencion.setText(medico.getDiasAtencion() == null ? "LUN,MAR,MIE,JUE,VIE" : medico.getDiasAtencion());
        if (medico.getEspecialidad() != null) cmbEspecialidad.setSelectedItem(medico.getEspecialidad());
    }

    private boolean validarFormulario() {
        if (ValidationUtil.esVacio(txtNombre.getText()) || ValidationUtil.esVacio(txtApellido.getText())) {
            AlertUtil.mostrarError(this, "Nombre y apellido son obligatorios.");
            return false;
        }
        if (ValidationUtil.esVacio(txtColegiatura.getText())) {
            AlertUtil.mostrarError(this, "La colegiatura es obligatoria.");
            return false;
        }
        try {
            LocalTime.parse(txtHorarioInicio.getText().trim(), FORMATO_HORA);
            LocalTime.parse(txtHorarioFin.getText().trim(), FORMATO_HORA);
        } catch (Exception e) {
            AlertUtil.mostrarError(this, "Los horarios deben tener el formato HH:mm.");
            return false;
        }
        if (cmbEspecialidad.getSelectedItem() == null) {
            AlertUtil.mostrarError(this, "Debes seleccionar una especialidad.");
            return false;
        }
        return true;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public void aplicarA(Medico medico) {
        medico.setNombre(txtNombre.getText().trim());
        medico.setApellido(txtApellido.getText().trim());
        medico.setColegiatura(txtColegiatura.getText().trim());
        medico.setTelefono(txtTelefono.getText().trim());
        medico.setHorarioInicio(LocalTime.parse(txtHorarioInicio.getText().trim(), FORMATO_HORA));
        medico.setHorarioFin(LocalTime.parse(txtHorarioFin.getText().trim(), FORMATO_HORA));
        medico.setDiasAtencion(txtDiasAtencion.getText().trim());
        medico.setEspecialidad((Especialidad) cmbEspecialidad.getSelectedItem());
    }
}
