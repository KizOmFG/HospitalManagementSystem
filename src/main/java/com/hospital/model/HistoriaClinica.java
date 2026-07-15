package com.hospital.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class HistoriaClinica {
    private Integer idHistoria;
    private Cita cita;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private LocalDateTime fechaRegistro;

    public HistoriaClinica() {
    }

    public HistoriaClinica(Integer idHistoria, Cita cita, String diagnostico, String tratamiento,
                            String observaciones, LocalDateTime fechaRegistro) {
        this.idHistoria = idHistoria;
        this.cita = cita;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.observaciones = observaciones;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdHistoria() {
        return idHistoria;
    }

    public void setIdHistoria(Integer idHistoria) {
        this.idHistoria = idHistoria;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HistoriaClinica that)) return false;
        return Objects.equals(idHistoria, that.idHistoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idHistoria);
    }

    @Override
    public String toString() {
        return "Historia #" + idHistoria;
    }
}
