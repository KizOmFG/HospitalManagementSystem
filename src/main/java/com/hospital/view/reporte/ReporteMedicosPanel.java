package com.hospital.view.reporte;

import com.hospital.controller.ReporteController;
import com.hospital.model.Medico;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import java.util.List;

public class ReporteMedicosPanel extends GenericCrudPanel<Medico, Integer> {

    public ReporteMedicosPanel(ReporteController controller) {
        super("Reporte de Medicos",
                List.of(
                        new ColumnConfig<>("Nombre", Medico::getNombreCompleto),
                        new ColumnConfig<>("Colegiatura", Medico::getColegiatura),
                        new ColumnConfig<>("Especialidad", Medico::getEspecialidad),
                        new ColumnConfig<>("Activo", Medico::isActivo)),
                List.<FormFieldConfig<Medico>>of(),
                new CrudPanelCallbacks<>() {
                    @Override
                    public List<Medico> listar() {
                        return controller.reporteMedicos();
                    }

                    @Override
                    public Medico crear(Medico entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public Medico actualizar(Integer id, Medico entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public void eliminar(Integer id) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public Integer idOf(Medico entidad) {
                        return entidad.getIdMedico();
                    }
                },
                Medico::new,
                true);
    }
}
