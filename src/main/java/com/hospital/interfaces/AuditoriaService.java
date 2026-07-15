package com.hospital.interfaces;

import java.util.List;
import com.hospital.model.Auditoria;

public interface AuditoriaService {
    void registrar(Integer idUsuario, String accion, String entidadAfectada, Integer idEntidad, String detalle);

    List<Auditoria> listarTodos();
}
