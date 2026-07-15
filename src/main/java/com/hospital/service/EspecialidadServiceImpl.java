package com.hospital.service;

import com.hospital.exception.DuplicateEntityException;
import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.EspecialidadRepository;
import com.hospital.interfaces.EspecialidadService;
import com.hospital.model.Especialidad;
import com.hospital.util.ValidationUtil;

import java.util.List;

public class EspecialidadServiceImpl implements EspecialidadService {

    private final EspecialidadRepository especialidadRepository;

    public EspecialidadServiceImpl(EspecialidadRepository especialidadRepository) {
        this.especialidadRepository = especialidadRepository;
    }

    @Override
    public Especialidad crear(Especialidad entidad) {
        validar(entidad);
        especialidadRepository.findByNombre(entidad.getNombre()).ifPresent(e -> {
            throw new DuplicateEntityException("nombre", entidad.getNombre());
        });
        return especialidadRepository.save(entidad);
    }

    @Override
    public Especialidad actualizar(Integer id, Especialidad entidad) {
        obtenerPorId(id);
        validar(entidad);
        entidad.setIdEspecialidad(id);
        return especialidadRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        especialidadRepository.deleteById(id);
    }

    @Override
    public Especialidad obtenerPorId(Integer id) {
        return especialidadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Especialidad", id));
    }

    @Override
    public List<Especialidad> listarTodos() {
        return especialidadRepository.findAll();
    }

    private void validar(Especialidad entidad) {
        if (ValidationUtil.esVacio(entidad.getNombre())) {
            throw new ValidationException("El nombre de la especialidad es obligatorio.");
        }
    }
}
