package com.hospital.interfaces;

import com.hospital.model.Auditoria;

import java.util.List;

public interface AuditoriaRepository {
    Auditoria save(Auditoria auditoria);

    List<Auditoria> findAll();
}
