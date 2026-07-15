package com.hospital.view.farmacia;

import com.hospital.controller.MedicamentoController;
import com.hospital.model.Medicamento;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

/** Pantalla delgada de Farmacia (medicamentos + inventario), reutilizando GenericCrudPanel. */
public class MedicamentoPanel extends GenericCrudPanel<Medicamento, Integer> {

    private static final Pattern ENTERO = Pattern.compile("^\\d+$");
    private static final Pattern DECIMAL = Pattern.compile("^\\d+(\\.\\d{1,2})?$");
    private static final Pattern FECHA = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    public MedicamentoPanel(MedicamentoController controller) {
        super("Gestion de Farmacia (Medicamentos)",
                List.of(
                        new ColumnConfig<>("Nombre", Medicamento::getNombre),
                        new ColumnConfig<>("Stock", Medicamento::getStock),
                        new ColumnConfig<>("Precio unitario", Medicamento::getPrecioUnitario),
                        new ColumnConfig<>("Vencimiento", Medicamento::getFechaVencimiento),
                        new ColumnConfig<>("Laboratorio", Medicamento::getLaboratorio)),
                List.of(
                        new FormFieldConfig<>("Nombre", Medicamento::getNombre, Medicamento::setNombre),
                        new FormFieldConfig<>("Descripcion", Medicamento::getDescripcion, Medicamento::setDescripcion),
                        new FormFieldConfig<>("Stock", m -> String.valueOf(m.getStock()),
                                (m, v) -> m.setStock(Integer.parseInt(v)), s -> ENTERO.matcher(s).matches(),
                                "El stock debe ser un numero entero."),
                        new FormFieldConfig<>("Precio unitario", m -> m.getPrecioUnitario().toString(),
                                (m, v) -> m.setPrecioUnitario(new BigDecimal(v)), s -> DECIMAL.matcher(s).matches(),
                                "El precio debe ser un numero valido (ej. 12.50)."),
                        new FormFieldConfig<>("Vencimiento (yyyy-MM-dd)",
                                m -> m.getFechaVencimiento() == null ? "" : m.getFechaVencimiento().toString(),
                                (m, v) -> m.setFechaVencimiento(v.isBlank() ? null : LocalDate.parse(v)),
                                s -> s.isBlank() || FECHA.matcher(s).matches(),
                                "La fecha debe tener el formato yyyy-MM-dd."),
                        new FormFieldConfig<>("Laboratorio", Medicamento::getLaboratorio, Medicamento::setLaboratorio)),
                new CrudPanelCallbacks<>() {
                    @Override
                    public List<Medicamento> listar() {
                        return controller.listarTodos();
                    }

                    @Override
                    public Medicamento crear(Medicamento entidad) {
                        return controller.crear(entidad);
                    }

                    @Override
                    public Medicamento actualizar(Integer id, Medicamento entidad) {
                        return controller.actualizar(id, entidad);
                    }

                    @Override
                    public void eliminar(Integer id) {
                        controller.eliminar(id);
                    }

                    @Override
                    public Integer idOf(Medicamento entidad) {
                        return entidad.getIdMedicamento();
                    }
                },
                () -> {
                    Medicamento m = new Medicamento();
                    m.setPrecioUnitario(BigDecimal.ZERO);
                    return m;
                },
                false);
    }
}
