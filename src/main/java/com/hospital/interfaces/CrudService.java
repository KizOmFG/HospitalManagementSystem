package com.hospital.interfaces;

import java.util.List;

/**
 * Contrato generico de la capa de servicio. Cada servicio especifico agrega
 * sus propias operaciones de negocio ademas de este CRUD base (SRP: el CRUD
 * generico vive aqui, las reglas de negocio de cada modulo viven en su
 * propia interfaz/implementacion).
 *
 * @param <T>  tipo de la entidad
 * @param <ID> tipo del identificador de la entidad
 */
public interface CrudService<T, ID> {

    T crear(T entidad);

    T actualizar(ID id, T entidad);

    void eliminar(ID id);

    T obtenerPorId(ID id);

    List<T> listarTodos();
}
