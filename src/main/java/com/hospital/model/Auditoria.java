package com.hospital.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Auditoria {
    private Integer idAuditoria;
    private Integer idUsuario;
    private String accion;
    private String entidadAfectada;
    private Integer idEntidad;
    private String detalle;
    private LocalDateTime fechaHora;
    private String ipOrigen;

    public Auditoria() {
    }

    public Auditoria(Integer idAuditoria, Integer idUsuario, String accion, String entidadAfectada,
                      Integer idEntidad, String detalle, LocalDateTime fechaHora, String ipOrigen) {
        this.idAuditoria = idAuditoria;
        this.idUsuario = idUsuario;
        this.accion = accion;
        this.entidadAfectada = entidadAfectada;
        this.idEntidad = idEntidad;
        this.detalle = detalle;
        this.fechaHora = fechaHora;
        this.ipOrigen = ipOrigen;
    }

    public Integer getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(Integer idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getEntidadAfectada() {
        return entidadAfectada;
    }

    public void setEntidadAfectada(String entidadAfectada) {
        this.entidadAfectada = entidadAfectada;
    }

    public Integer getIdEntidad() {
        return idEntidad;
    }

    public void setIdEntidad(Integer idEntidad) {
        this.idEntidad = idEntidad;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getIpOrigen() {
        return ipOrigen;
    }

    public void setIpOrigen(String ipOrigen) {
        this.ipOrigen = ipOrigen;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Auditoria that)) return false;
        return Objects.equals(idAuditoria, that.idAuditoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAuditoria);
    }

    @Override
    public String toString() {
        return accion + " - " + entidadAfectada;
    }
}
