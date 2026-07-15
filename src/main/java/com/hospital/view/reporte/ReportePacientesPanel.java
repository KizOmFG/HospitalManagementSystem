package com.hospital.view.reporte;

import com.hospital.controller.ReporteController;
import com.hospital.model.Paciente;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import java.util.List;

public class ReportePacientesPanel extends GenericCrudPanel<Paciente, Integer> {

    public ReportePacientesPanel(ReporteController controller) {
        super("Reporte de Pacientes",
                List.of(
                        new ColumnConfig<>("DNI", Paciente::getDni),
                        new ColumnConfig<>("Nombre", Paciente::getNombreCompleto),
                        new ColumnConfig<>("Telefono", Paciente::getTelefono),
                        new ColumnConfig<>("Tipo de seguro", Paciente::getTipoSeguro),
                        new ColumnConfig<>("Activo", Paciente::isActivo)),
                List.<FormFieldConfig<Paciente>>of(),
                new CrudPanelCallbacks<>() {
                    @Override
                    public List<Paciente> listar() {
                        return controller.reportePacientes();
                    }

                    @Override
                    public Paciente crear(Paciente entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public Paciente actualizar(Integer id, Paciente entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public void eliminar(Integer id) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public Integer idOf(Paciente entidad) {
                        return entidad.getIdPaciente();
                    }
                },
                Paciente::new,
                true);
    }
}
