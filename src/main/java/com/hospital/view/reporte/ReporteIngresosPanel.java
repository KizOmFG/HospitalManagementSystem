package com.hospital.view.reporte;

import com.hospital.controller.ReporteController;
import com.hospital.model.IngresoMensual;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import java.util.List;

public class ReporteIngresosPanel extends GenericCrudPanel<IngresoMensual, String> {

    public ReporteIngresosPanel(ReporteController controller) {
        super("Reporte de Ingresos",
                List.of(
                        new ColumnConfig<>("Periodo", IngresoMensual::getPeriodo),
                        new ColumnConfig<>("Metodo de pago", IngresoMensual::metodoPago),
                        new ColumnConfig<>("Total ingresos", IngresoMensual::totalIngresos),
                        new ColumnConfig<>("Cantidad de pagos", IngresoMensual::cantidadPagos)),
                List.<FormFieldConfig<IngresoMensual>>of(),
                new CrudPanelCallbacks<>() {
                    @Override
                    public List<IngresoMensual> listar() {
                        return controller.reporteIngresos();
                    }

                    @Override
                    public IngresoMensual crear(IngresoMensual entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public IngresoMensual actualizar(String id, IngresoMensual entidad) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public void eliminar(String id) {
                        throw new UnsupportedOperationException("Reporte de solo lectura.");
                    }

                    @Override
                    public String idOf(IngresoMensual entidad) {
                        return entidad.getPeriodo() + "-" + entidad.metodoPago();
                    }
                },
                () -> null,
                true);
    }
}
