package com.hospital.view.pago;

import com.hospital.model.MetodoPago;
import com.hospital.model.Paciente;
import com.hospital.model.TipoSeguro;
import com.hospital.util.AlertUtil;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * Formulario de registro de pago. El paciente selecciona el metodo de pago
 * (Visa/Mastercard/Yape/Plin -> patron Adapter) y el sistema ya conoce su
 * tipo de seguro (Particular/ESSALUD/SIS/Seguro Privado -> patron Strategy),
 * usado por PagoService para calcular el monto final antes de procesar el
 * pago.
 */
public class PagoFormDialog extends JDialog {

    private final JComboBox<Paciente> cmbPaciente;
    private final JTextField txtMontoBase = new JTextField(15);
    private final JComboBox<MetodoPago> cmbMetodoPago = new JComboBox<>(MetodoPago.values());
    private final JComboBox<TipoSeguro> cmbTipoSeguro = new JComboBox<>(TipoSeguro.values());

    private boolean confirmado = false;

    public PagoFormDialog(Frame owner, List<Paciente> pacientes) {
        super(owner, "Registrar Pago", true);
        cmbPaciente = new JComboBox<>(pacientes.toArray(new Paciente[0]));
        cmbPaciente.addActionListener(e -> sincronizarTipoSeguro());
        construirUI();
        sincronizarTipoSeguro();
    }

    private void sincronizarTipoSeguro() {
        Paciente seleccionado = (Paciente) cmbPaciente.getSelectedItem();
        if (seleccionado != null) cmbTipoSeguro.setSelectedItem(seleccionado.getTipoSeguro());
    }

    private void construirUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] etiquetas = {"Paciente:", "Monto base (S/.):", "Metodo de pago:", "Tipo de seguro aplicado:"};
        JComponent[] campos = {cmbPaciente, txtMontoBase, cmbMetodoPago, cmbTipoSeguro};

        for (int i = 0; i < etiquetas.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            panel.add(new JLabel(etiquetas[i]), gbc);
            gbc.gridx = 1;
            panel.add(campos[i], gbc);
        }

        JButton btnGuardar = new JButton("Procesar Pago");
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
        if (cmbPaciente.getSelectedItem() == null) {
            AlertUtil.mostrarError(this, "Debes seleccionar un paciente.");
            return false;
        }
        try {
            BigDecimal monto = new BigDecimal(txtMontoBase.getText().trim());
            if (monto.compareTo(BigDecimal.ZERO) < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            AlertUtil.mostrarError(this, "El monto base debe ser un numero valido mayor o igual a 0.");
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

    public BigDecimal getMontoBase() {
        return new BigDecimal(txtMontoBase.getText().trim());
    }

    public MetodoPago getMetodoPago() {
        return (MetodoPago) cmbMetodoPago.getSelectedItem();
    }

    public TipoSeguro getTipoSeguro() {
        return (TipoSeguro) cmbTipoSeguro.getSelectedItem();
    }
}
