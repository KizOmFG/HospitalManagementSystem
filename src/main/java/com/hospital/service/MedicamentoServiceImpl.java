package com.hospital.service;

import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.MedicamentoRepository;
import com.hospital.interfaces.MedicamentoService;
import com.hospital.model.Medicamento;
import com.hospital.util.ValidationUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MedicamentoServiceImpl implements MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoServiceImpl(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    @Override
    public Medicamento crear(Medicamento entidad) {
        validar(entidad);
        return medicamentoRepository.save(entidad);
    }

    @Override
    public Medicamento actualizar(Integer id, Medicamento entidad) {
        obtenerPorId(id);
        validar(entidad);
        entidad.setIdMedicamento(id);
        return medicamentoRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        medicamentoRepository.deleteById(id);
    }

    @Override
    public Medicamento obtenerPorId(Integer id) {
        return medicamentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medicamento", id));
    }

    @Override
    public List<Medicamento> listarTodos() {
        return new ArrayList<>(medicamentoRepository.findAll());
    }

    @Override
    public List<Medicamento> listarStockBajo() {
        return medicamentoRepository.findStockBajo();
    }

    private void validar(Medicamento entidad) {
        List<String> errores = new ArrayList<>();
        if (ValidationUtil.esVacio(entidad.getNombre())) errores.add("El nombre es obligatorio.");
        if (entidad.getStock() < 0) errores.add("El stock no puede ser negativo.");
        if (entidad.getPrecioUnitario() == null || entidad.getPrecioUnitario().compareTo(BigDecimal.ZERO) < 0) {
            errores.add("El precio unitario no puede ser negativo.");
        }
        if (!errores.isEmpty()) throw new ValidationException(errores);
    }
}
