package com.hospital.view.paciente;

import com.hospital.controller.HistoriaClinicaController;
import com.hospital.exception.HospitalException;
import com.hospital.model.HistoriaClinica;
import com.hospital.model.Paciente;
import com.hospital.util.AlertUtil;
import com.hospital.util.DateUtil;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Historial clinico de un paciente (solo lectura), consultado por paciente ya que un paciente puede tener varias citas atendidas. */
public class HistoriaClinicaDialog extends JDialog {

    public HistoriaClinicaDialog(Frame owner, HistoriaClinicaController controller, Paciente paciente) {
        super(owner, "Historia Clinica - " + paciente.getNombreCompleto(), true);
        setSize(700, 400);
        setLocationRelativeTo(owner);

        List<ColumnConfig<HistoriaClinica>> columnas = List.of(
                new ColumnConfig<>("Cita", h -> h.getCita().getIdCita()),
                new ColumnConfig<>("Fecha registro", h -> DateUtil.formatear(h.getFechaRegistro())),
                new ColumnConfig<>("Diagnostico", HistoriaClinica::getDiagnostico),
                new ColumnConfig<>("Tratamiento", HistoriaClinica::getTratamiento),
                new ColumnConfig<>("Observaciones", HistoriaClinica::getObservaciones));

        CrudPanelCallbacks<HistoriaClinica, Integer> callbacks = new CrudPanelCallbacks<>() {
            @Override
            public List<HistoriaClinica> listar() {
                try {
                    return controller.listarPorPaciente(paciente.getIdPaciente());
                } catch (HospitalException e) {
                    AlertUtil.mostrarError(HistoriaClinicaDialog.this, e.getMessage());
                    return List.of();
                }
            }

            @Override
            public HistoriaClinica crear(HistoriaClinica entidad) {
                throw new UnsupportedOperationException("Panel de solo lectura.");
            }

            @Override
            public HistoriaClinica actualizar(Integer id, HistoriaClinica entidad) {
                throw new UnsupportedOperationException("Panel de solo lectura.");
            }

            @Override
            public void eliminar(Integer id) {
                throw new UnsupportedOperationException("Panel de solo lectura.");
            }

            @Override
            public Integer idOf(HistoriaClinica entidad) {
                return entidad.getIdHistoria();
            }
        };

        GenericCrudPanel<HistoriaClinica, Integer> panel = new GenericCrudPanel<>(
                "Historia clinica de " + paciente.getNombreCompleto(), columnas, List.<FormFieldConfig<HistoriaClinica>>of(),
                callbacks, HistoriaClinica::new, true);

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
    }
}
