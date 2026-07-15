package com.hospital.view.reporte;

import com.hospital.controller.ReporteController;
import com.hospital.model.Cita;
import com.hospital.util.DateUtil;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import java.util.List;

public class ReporteCitasPanel extends GenericCrudPanel<Cita, Integer> {

    public ReporteCitasPanel(ReporteController controller) {
        super("Reporte de Citas",
                List.of(
                        new ColumnConfig<>("Paciente", c -> c.getPaciente().getNombreCompleto()),
                        new ColumnConfig<>("Medico", c -> c.getMedico().getNombreCompleto()),
                        new ColumnConfig<>("Fecha y hora", c -> DateUtil.formatear(c.getFechaHora())),
                        new ColumnConfig<>("Estado", Cita::getEstado),
                        new ColumnConfig<>("Motivo", Cita::getMotivo)),
                List.<FormFieldConfig<Cita>>of(),
                new CrudPanelCallbacks<>() {
                    @Override
                    public List<Cita> listar() {
                        return controller.reporteCitas();
                    }

                    @Override
                    public Cita crear(Cita entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public Cita actualizar(Integer id, Cita entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public void eliminar(Integer id) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public Integer idOf(Cita entidad) {
                        return entidad.getIdCita();
                    }
                },
                Cita::new,
                true);
    }
}
