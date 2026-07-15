package com.hospital.controller;

import com.hospital.interfaces.MedicamentoService;
import com.hospital.model.Medicamento;

import java.util.List;

public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }

    public Medicamento crear(Medicamento medicamento) {
        return medicamentoService.crear(medicamento);
    }

    public Medicamento actualizar(Integer id, Medicamento medicamento) {
        return medicamentoService.actualizar(id, medicamento);
    }

    public void eliminar(Integer id) {
        medicamentoService.eliminar(id);
    }

    public List<Medicamento> listarTodos() {
        return medicamentoService.listarTodos();
    }

    public List<Medicamento> listarStockBajo() {
        return medicamentoService.listarStockBajo();
    }
}
