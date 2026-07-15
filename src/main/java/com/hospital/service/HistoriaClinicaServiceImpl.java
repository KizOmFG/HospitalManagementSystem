package com.hospital.service;

import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.HistoriaClinicaRepository;
import com.hospital.interfaces.HistoriaClinicaService;
import com.hospital.model.HistoriaClinica;
import com.hospital.util.ValidationUtil;

import java.util.ArrayList;
import java.util.List;

public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaClinicaRepository;

    public HistoriaClinicaServiceImpl(HistoriaClinicaRepository historiaClinicaRepository) {
        this.historiaClinicaRepository = historiaClinicaRepository;
    }

    @Override
    public HistoriaClinica crear(HistoriaClinica entidad) {
        validar(entidad);
        historiaClinicaRepository.findByCita(entidad.getCita().getIdCita()).ifPresent(h -> {
            throw new ValidationException("La cita #" + entidad.getCita().getIdCita() + " ya tiene una historia clinica registrada.");
        });
        return historiaClinicaRepository.save(entidad);
    }

    @Override
    public HistoriaClinica actualizar(Integer id, HistoriaClinica entidad) {
        obtenerPorId(id);
        validar(entidad);
        entidad.setIdHistoria(id);
        return historiaClinicaRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        historiaClinicaRepository.deleteById(id);
    }

    @Override
    public HistoriaClinica obtenerPorId(Integer id) {
        return historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Historia Clinica", id));
    }

    @Override
    public List<HistoriaClinica> listarTodos() {
        return new ArrayList<>(historiaClinicaRepository.findAll());
    }

    @Override
    public HistoriaClinica buscarPorCita(Integer idCita) {
        return historiaClinicaRepository.findByCita(idCita)
                .orElseThrow(() -> new EntityNotFoundException("Historia Clinica de la cita", idCita));
    }

    @Override
    public List<HistoriaClinica> listarPorPaciente(Integer idPaciente) {
        return historiaClinicaRepository.findByPaciente(idPaciente);
    }

    private void validar(HistoriaClinica entidad) {
        if (entidad.getCita() == null) {
            throw new ValidationException("La historia clinica debe estar asociada a una cita.");
        }
        if (ValidationUtil.esVacio(entidad.getDiagnostico())) {
            throw new ValidationException("El diagnostico es obligatorio.");
        }
    }
}
