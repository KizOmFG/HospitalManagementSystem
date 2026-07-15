package com.hospital.view.components;

import java.util.List;

/**
 * Unico punto de acoplamiento entre {@link GenericCrudPanel} y el resto de
 * la aplicacion: el panel jamas importa un Service ni un Controller
 * concreto, solo esta interfaz. Cada pantalla delgada (Especialidad,
 * Medicamento, Reportes, HistoriaClinica) la implementa reenviando cada
 * metodo a su propio Controller en una linea.
 */
public interface CrudPanelCallbacks<T, ID> {

    List<T> listar();

    T crear(T entidad);

    T actualizar(ID id, T entidad);

    void eliminar(ID id);

    ID idOf(T entidad);
}
