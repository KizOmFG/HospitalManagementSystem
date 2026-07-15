package com.hospital.interfaces;

import com.hospital.model.Medicamento;

import java.util.List;

public interface MedicamentoService extends CrudService<Medicamento, Integer> {
    List<Medicamento> listarStockBajo();
}
