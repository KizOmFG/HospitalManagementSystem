package com.hospital.interfaces;

import com.hospital.model.Medicamento;

import java.util.List;

public interface MedicamentoRepository extends CrudRepository<Medicamento, Integer> {
    List<Medicamento> findStockBajo();
}
