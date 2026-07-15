package com.hospital.view.pago;

import com.hospital.controller.PacienteController;
import com.hospital.controller.PagoController;
import com.hospital.exception.HospitalException;
import com.hospital.model.Pago;
import com.hospital.util.AlertUtil;
import com.hospital.util.DateUtil;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.TableModelAdapter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PagoPanel extends JPanel {

    private final PagoController pagoController;
    private final PacienteController pacienteController;

    private final TableModelAdapter<Pago> tableModel;
    private final JTable table;

    public PagoPanel(PagoController pagoController, PacienteController pacienteController) {
        super(new BorderLayout(8, 8));
        this.pagoController = pagoController;
        this.pacienteController = pacienteController;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<ColumnConfig<Pago>> columnas = List.of(
                new ColumnConfig<>("Paciente", p -> p.getPaciente().getNombreCompleto()),
                new ColumnConfig<>("Monto", Pago::getMonto),
                new ColumnConfig<>("Metodo de pago", Pago::getMetodoPago),
                new ColumnConfig<>("Seguro aplicado", Pago::getTipoSeguroAplicado),
                new ColumnConfig<>("Estado", Pago::getEstado),
                new ColumnConfig<>("Referencia", Pago::getReferenciaTransaccion),
                new ColumnConfig<>("Fecha", p -> DateUtil.formatear(p.getFechaPago())));

        JLabel lblTitulo = new JLabel("Gestion de Pagos");
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 16f));
        add(lblTitulo, BorderLayout.NORTH);

        tableModel = new TableModelAdapter<>(columnas);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnNuevo = new JButton("Registrar Pago");
        JButton btnRefrescar = new JButton("Refrescar");
        btnNuevo.addActionListener(e -> registrarPago());
        btnRefrescar.addActionListener(e -> refrescar());
        botones.add(btnRefrescar);
        botones.add(btnNuevo);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private void refrescar() {
        try {
            tableModel.setData(pagoController.listarTodos());
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private void registrarPago() {
        Frame owner = (Frame) SwingUtilities.getWindowAncestor(this);
        try {
            PagoFormDialog dialog = new PagoFormDialog(owner, pacienteController.listarTodos());
            dialog.setVisible(true);
            if (dialog.isConfirmado()) {
                Pago pago = new Pago();
                pago.setPaciente(dialog.getPacienteSeleccionado());
                pago.setMonto(dialog.getMontoBase());
                pago.setMetodoPago(dialog.getMetodoPago());
                pago.setTipoSeguroAplicado(dialog.getTipoSeguro());
                pagoController.registrarPago(pago);
                AlertUtil.mostrarInfo(this, "Pago procesado correctamente. Monto final: " + pago.getMonto());
                refrescar();
            }
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }
}
