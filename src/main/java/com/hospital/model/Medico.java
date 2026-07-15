package com.hospital.model;

import java.time.LocalTime;
import java.util.Objects;

public class Medico {
    private Integer idMedico;
    private Integer idUsuario;
    private Especialidad especialidad;
    private String nombre;
    private String apellido;
    private String colegiatura;
    private String telefono;
    private LocalTime horarioInicio = LocalTime.of(8, 0);
    private LocalTime horarioFin = LocalTime.of(17, 0);
    private String diasAtencion = "LUN,MAR,MIE,JUE,VIE";
    private boolean activo = true;

    public Medico() {
    }

    public Medico(Integer idMedico, Integer idUsuario, Especialidad especialidad, String nombre, String apellido,
                  String colegiatura, String telefono, LocalTime horarioInicio, LocalTime horarioFin,
                  String diasAtencion, boolean activo) {
        this.idMedico = idMedico;
        this.idUsuario = idUsuario;
        this.especialidad = especialidad;
        this.nombre = nombre;
        this.apellido = apellido;
        this.colegiatura = colegiatura;
        this.telefono = telefono;
        this.horarioInicio = horarioInicio;
        this.horarioFin = horarioFin;
        this.diasAtencion = diasAtencion;
        this.activo = activo;
    }

    public Integer getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(Integer idMedico) {
        this.idMedico = idMedico;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String getColegiatura() {
        return colegiatura;
    }

    public void setColegiatura(String colegiatura) {
        this.colegiatura = colegiatura;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public LocalTime getHorarioFin() {
        return horarioFin;
    }

    public void setHorarioFin(LocalTime horarioFin) {
        this.horarioFin = horarioFin;
    }

    public String getDiasAtencion() {
        return diasAtencion;
    }

    public void setDiasAtencion(String diasAtencion) {
        this.diasAtencion = diasAtencion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Medico medico)) return false;
        return Objects.equals(idMedico, medico.idMedico);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMedico);
    }

    @Override
    public String toString() {
        return "Dr(a). " + getNombreCompleto();
    }
}
