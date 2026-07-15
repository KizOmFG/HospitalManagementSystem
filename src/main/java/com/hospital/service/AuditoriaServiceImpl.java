package com.hospital.service;

import com.hospital.interfaces.AuditoriaRepository;
import com.hospital.interfaces.AuditoriaService;
import com.hospital.model.Auditoria;

import java.time.LocalDateTime;
import java.util.List;

/**
 * SRP: unica responsabilidad es registrar y listar eventos de auditoria.
 * DIP: depende de {@link AuditoriaRepository} (interfaz), no de una
 * implementacion JDBC concreta.
 */
public class AuditoriaServiceImpl implements AuditoriaService {

    private final AuditoriaRepository auditoriaRepository;

    public AuditoriaServiceImpl(AuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    @Override
    public void registrar(Integer idUsuario, String accion, String entidadAfectada, Integer idEntidad, String detalle) {
        Auditoria auditoria = new Auditoria(null, idUsuario, accion, entidadAfectada, idEntidad, detalle,
                LocalDateTime.now(), null);
        auditoriaRepository.save(auditoria);
    }

    @Override
    public List<Auditoria> listarTodos() {
        return auditoriaRepository.findAll();
    }
}
