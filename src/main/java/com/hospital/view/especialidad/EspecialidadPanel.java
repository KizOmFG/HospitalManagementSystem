package com.hospital.view.especialidad;

import com.hospital.controller.EspecialidadController;
import com.hospital.model.Especialidad;
import com.hospital.view.components.ColumnConfig;
import com.hospital.view.components.CrudPanelCallbacks;
import com.hospital.view.components.FormFieldConfig;
import com.hospital.view.components.GenericCrudPanel;

import java.util.List;

/** Pantalla delgada: solo declara columnas/campos y reenvia al controller. */
public class EspecialidadPanel extends GenericCrudPanel<Especialidad, Integer> {

    public EspecialidadPanel(EspecialidadController controller) {
        super("Gestion de Especialidades",
                List.of(
                        new ColumnConfig<>("Nombre", Especialidad::getNombre),
                        new ColumnConfig<>("Descripcion", Especialidad::getDescripcion)),
                List.of(
                        new FormFieldConfig<>("Nombre", Especialidad::getNombre, Especialidad::setNombre),
                        new FormFieldConfig<>("Descripcion", Especialidad::getDescripcion, Especialidad::setDescripcion)),
                new CrudPanelCallbacks<>() {
                    @Override
                    public List<Especialidad> listar() {
                        return controller.listarTodos();
                    }

                    @Override
                    public Especialidad crear(Especialidad entidad) {
                        return controller.crear(entidad);
                    }

                    @Override
                    public Especialidad actualizar(Integer id, Especialidad entidad) {
                        return controller.actualizar(id, entidad);
                    }

                    @Override
                    public void eliminar(Integer id) {
                        controller.eliminar(id);
                    }

                    @Override
                    public Integer idOf(Especialidad entidad) {
                        return entidad.getIdEspecialidad();
                    }
                },
                Especialidad::new,
                false);
    }
}
