package com.hospital.service;

import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.interfaces.CitaRepository;
import com.hospital.interfaces.CitaService;
import com.hospital.model.Cita;
import com.hospital.model.EstadoCita;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;

    public CitaServiceImpl(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    @Override
    public Cita crear(Cita entidad) {
        validar(entidad);
        if (!estaDisponible(entidad.getMedico().getIdMedico(), entidad.getFechaHora())) {
            throw new ValidationException("El medico ya tiene una cita programada en ese horario.");
        }
        entidad.setEstado(EstadoCita.PROGRAMADA);
        return citaRepository.save(entidad);
    }

    @Override
    public Cita actualizar(Integer id, Cita entidad) {
        obtenerPorId(id);
        validar(entidad);
        entidad.setIdCita(id);
        return citaRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        citaRepository.deleteById(id);
    }

    @Override
    public Cita obtenerPorId(Integer id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cita", id));
    }

    @Override
    public List<Cita> listarTodos() {
        return new ArrayList<>(citaRepository.findAll());
    }

    @Override
    public List<Cita> listarPorPaciente(Integer idPaciente) {
        return citaRepository.findByPaciente(idPaciente);
    }

    @Override
    public List<Cita> listarPorMedico(Integer idMedico) {
        return citaRepository.findByMedico(idMedico);
    }

    @Override
    public boolean estaDisponible(Integer idMedico, LocalDateTime fechaHora) {
        return !citaRepository.existeConflictoHorario(idMedico, fechaHora);
    }

    @Override
    public Cita cancelar(Integer idCita) {
        Cita cita = obtenerPorId(idCita);
        cita.setEstado(EstadoCita.CANCELADA);
        return citaRepository.update(cita);
    }

    private void validar(Cita entidad) {
        List<String> errores = new ArrayList<>();
        if (entidad.getPaciente() == null) errores.add("Debe seleccionar un paciente.");
        if (entidad.getMedico() == null) errores.add("Debe seleccionar un medico.");
        if (entidad.getFechaHora() == null) errores.add("Debe indicar fecha y hora de la cita.");
        else if (entidad.getFechaHora().isBefore(LocalDateTime.now())) {
            errores.add("La fecha de la cita no puede ser en el pasado.");
        }
        if (!errores.isEmpty()) throw new ValidationException(errores);
    }
}
