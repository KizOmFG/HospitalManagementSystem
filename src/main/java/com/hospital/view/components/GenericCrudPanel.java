package com.hospital.view.components;

import com.hospital.exception.HospitalException;
import com.hospital.util.AlertUtil;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Panel CRUD generico reutilizado por las pantallas de Especialidad,
 * Farmacia (Medicamento), Historia Clinica y los Reportes (en modo solo
 * lectura). Evita duplicar el mismo boilerplate de JTable + botones +
 * dialogo de formulario en cada modulo "sencillo": la pantalla especifica
 * solo declara columnas, campos de formulario y una implementacion de
 * {@link CrudPanelCallbacks} que reenvia a su propio Controller.
 *
 * @param <T>  tipo de entidad mostrada
 * @param <ID> tipo del identificador de la entidad
 */
public class GenericCrudPanel<T, ID> extends JPanel {

    private final List<FormFieldConfig<T>> formFields;
    private final CrudPanelCallbacks<T, ID> callbacks;
    private final Supplier<T> emptyEntitySupplier;

    private final TableModelAdapter<T> tableModel;
    private final JTable table;

    public GenericCrudPanel(String titulo, List<ColumnConfig<T>> columns, List<FormFieldConfig<T>> formFields,
                             CrudPanelCallbacks<T, ID> callbacks, Supplier<T> emptyEntitySupplier, boolean readOnly) {
        super(new BorderLayout(8, 8));
        this.formFields = formFields;
        this.callbacks = callbacks;
        this.emptyEntitySupplier = emptyEntitySupplier;

        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 16f));
        add(lblTitulo, BorderLayout.NORTH);

        tableModel = new TableModelAdapter<>(columns);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> refrescar());
        botones.add(btnRefrescar);

        if (!readOnly) {
            JButton btnNuevo = new JButton("Nuevo");
            JButton btnEditar = new JButton("Editar");
            JButton btnEliminar = new JButton("Eliminar");
            btnNuevo.addActionListener(e -> abrirDialogoNuevo());
            btnEditar.addActionListener(e -> abrirDialogoEditar());
            btnEliminar.addActionListener(e -> eliminarSeleccionado());
            botones.add(btnNuevo);
            botones.add(btnEditar);
            botones.add(btnEliminar);
        }
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    public void refrescar() {
        try {
            tableModel.setData(callbacks.listar());
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }

    private void abrirDialogoNuevo() {
        T entidad = emptyEntitySupplier.get();
        if (mostrarFormulario("Nuevo registro", entidad)) {
            try {
                callbacks.crear(entidad);
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }

    private void abrirDialogoEditar() {
        int fila = table.getSelectedRow();
        if (fila < 0) {
            AlertUtil.mostrarInfo(this, "Selecciona una fila de la tabla.");
            return;
        }
        T entidad = tableModel.getRow(fila);
        if (mostrarFormulario("Editar registro", entidad)) {
            try {
                callbacks.actualizar(callbacks.idOf(entidad), entidad);
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }

    private void eliminarSeleccionado() {
        int fila = table.getSelectedRow();
        if (fila < 0) {
            AlertUtil.mostrarInfo(this, "Selecciona una fila de la tabla.");
            return;
        }
        T entidad = tableModel.getRow(fila);
        if (AlertUtil.confirmar(this, "¿Deseas eliminar el registro seleccionado?")) {
            try {
                callbacks.eliminar(callbacks.idOf(entidad));
                refrescar();
            } catch (HospitalException e) {
                AlertUtil.mostrarError(this, e.getMessage());
            }
        }
    }

    private boolean mostrarFormulario(String titulo, T entidad) {
        JPanel panel = new JPanel(new GridLayout(formFields.size(), 2, 6, 6));
        List<JTextField> campos = new ArrayList<>();
        for (FormFieldConfig<T> field : formFields) {
            panel.add(new JLabel(field.label() + ":"));
            String valorActual = field.getter().apply(entidad);
            JTextField txt = new JTextField(valorActual == null ? "" : valorActual);
            campos.add(txt);
            panel.add(txt);
        }

        while (true) {
            int resultado = JOptionPane.showConfirmDialog(this, panel, titulo,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (resultado != JOptionPane.OK_OPTION) return false;

            boolean valido = true;
            for (int i = 0; i < formFields.size(); i++) {
                FormFieldConfig<T> field = formFields.get(i);
                String valor = campos.get(i).getText();
                if (!field.validator().test(valor)) {
                    AlertUtil.mostrarError(this, field.mensajeError() != null
                            ? field.mensajeError() : "Valor invalido para: " + field.label());
                    valido = false;
                    break;
                }
            }
            if (!valido) continue;

            for (int i = 0; i < formFields.size(); i++) {
                formFields.get(i).setter().accept(entidad, campos.get(i).getText());
            }
            return true;
        }
    }
}
