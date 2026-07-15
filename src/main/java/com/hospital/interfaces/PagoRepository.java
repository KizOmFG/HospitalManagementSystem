package com.hospital.interfaces;

import com.hospital.model.Pago;

import java.util.List;

public interface PagoRepository extends CrudRepository<Pago, Integer> {
    List<Pago> findByPaciente(Integer idPaciente);
}
