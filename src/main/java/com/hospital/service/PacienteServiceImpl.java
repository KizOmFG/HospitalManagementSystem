package com.hospital.service;

import com.hospital.exception.DuplicateEntityException;
import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.PacienteRepository;
import com.hospital.interfaces.PacienteService;
import com.hospital.model.Paciente;
import com.hospital.util.ValidationUtil;

import java.util.ArrayList;
import java.util.List;

public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteServiceImpl(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public Paciente crear(Paciente entidad) {
        validar(entidad);
        pacienteRepository.findByDni(entidad.getDni()).ifPresent(p -> {
            throw new DuplicateEntityException("dni", entidad.getDni());
        });
        return pacienteRepository.save(entidad);
    }

    @Override
    public Paciente actualizar(Integer id, Paciente entidad) {
        obtenerPorId(id);
        validar(entidad);
        entidad.setIdPaciente(id);
        return pacienteRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        pacienteRepository.deleteById(id);
    }

    @Override
    public Paciente obtenerPorId(Integer id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente", id));
    }

    @Override
    public List<Paciente> listarTodos() {
        return new ArrayList<>(pacienteRepository.findAll());
    }

    @Override
    public Paciente buscarPorDni(String dni) {
        return pacienteRepository.findByDni(dni)
                .orElseThrow(() -> new EntityNotFoundException("Paciente con DNI", dni));
    }

    private void validar(Paciente entidad) {
        List<String> errores = new ArrayList<>();
        if (!ValidationUtil.esDniValido(entidad.getDni())) {
            errores.add("El DNI debe contener exactamente 8 digitos.");
        }
        if (ValidationUtil.esVacio(entidad.getNombre())) {
            errores.add("El nombre es obligatorio.");
        }
        if (ValidationUtil.esVacio(entidad.getApellido())) {
            errores.add("El apellido es obligatorio.");
        }
        if (entidad.getEmail() != null && !entidad.getEmail().isBlank() && !ValidationUtil.esEmailValido(entidad.getEmail())) {
            errores.add("El email no tiene un formato valido.");
        }
        if (!errores.isEmpty()) {
            throw new ValidationException(errores);
        }
    }
}
