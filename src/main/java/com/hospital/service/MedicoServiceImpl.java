package com.hospital.service;

import com.hospital.exception.DuplicateEntityException;
import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.MedicoRepository;
import com.hospital.interfaces.MedicoService;
import com.hospital.model.Medico;
import com.hospital.util.ValidationUtil;

import java.util.ArrayList;
import java.util.List;

public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoServiceImpl(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @Override
    public Medico crear(Medico entidad) {
        validar(entidad);
        medicoRepository.findByColegiatura(entidad.getColegiatura()).ifPresent(m -> {
            throw new DuplicateEntityException("colegiatura", entidad.getColegiatura());
        });
        return medicoRepository.save(entidad);
    }

    @Override
    public Medico actualizar(Integer id, Medico entidad) {
        obtenerPorId(id);
        validar(entidad);
        entidad.setIdMedico(id);
        return medicoRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        medicoRepository.deleteById(id);
    }

    @Override
    public Medico obtenerPorId(Integer id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Medico", id));
    }

    @Override
    public List<Medico> listarTodos() {
        return new ArrayList<>(medicoRepository.findAll());
    }

    @Override
    public List<Medico> listarPorEspecialidad(Integer idEspecialidad) {
        return medicoRepository.findByEspecialidad(idEspecialidad);
    }

    private void validar(Medico entidad) {
        List<String> errores = new ArrayList<>();
        if (ValidationUtil.esVacio(entidad.getNombre())) errores.add("El nombre es obligatorio.");
        if (ValidationUtil.esVacio(entidad.getApellido())) errores.add("El apellido es obligatorio.");
        if (ValidationUtil.esVacio(entidad.getColegiatura())) errores.add("La colegiatura es obligatoria.");
        if (entidad.getEspecialidad() == null) errores.add("Debe seleccionar una especialidad.");
        if (entidad.getHorarioInicio() != null && entidad.getHorarioFin() != null
                && !entidad.getHorarioInicio().isBefore(entidad.getHorarioFin())) {
            errores.add("El horario de inicio debe ser anterior al horario de fin.");
        }
        if (!errores.isEmpty()) throw new ValidationException(errores);
    }
}
