package com.hospital.interfaces;

import java.util.List;
import java.util.Optional;

/**
 * Contrato generico de acceso a datos (patron DAO). Los servicios dependen
 * de esta interfaz -y de sus especializaciones- en vez de una clase JDBC
 * concreta: es la base del Principio de Inversion de Dependencias (DIP).
 *
 * @param <T>  tipo de la entidad
 * @param <ID> tipo del identificador de la entidad
 */
public interface CrudRepository<T, ID> {

    T save(T entidad);

    T update(T entidad);

    void deleteById(ID id);

    Optional<T> findById(ID id);

    List<T> findAll();
}
