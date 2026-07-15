package com.hospital.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Pago {
    private Integer idPago;
    private Integer idCita;
    private Paciente paciente;
    private BigDecimal monto;
    private MetodoPago metodoPago;
    private TipoSeguro tipoSeguroAplicado;
    private EstadoPago estado = EstadoPago.PENDIENTE;
    private String referenciaTransaccion;
    private LocalDateTime fechaPago;

    public Pago() {
    }

    public Pago(Integer idPago, Integer idCita, Paciente paciente, BigDecimal monto, MetodoPago metodoPago,
                TipoSeguro tipoSeguroAplicado, EstadoPago estado, String referenciaTransaccion,
                LocalDateTime fechaPago) {
        this.idPago = idPago;
        this.idCita = idCita;
        this.paciente = paciente;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.tipoSeguroAplicado = tipoSeguroAplicado;
        this.estado = estado;
        this.referenciaTransaccion = referenciaTransaccion;
        this.fechaPago = fechaPago;
    }

    public Integer getIdPago() {
        return idPago;
    }

    public void setIdPago(Integer idPago) {
        this.idPago = idPago;
    }

    public Integer getIdCita() {
        return idCita;
    }

    public void setIdCita(Integer idCita) {
        this.idCita = idCita;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public TipoSeguro getTipoSeguroAplicado() {
        return tipoSeguroAplicado;
    }

    public void setTipoSeguroAplicado(TipoSeguro tipoSeguroAplicado) {
        this.tipoSeguroAplicado = tipoSeguroAplicado;
    }

    public EstadoPago getEstado() {
        return estado;
    }

    public void setEstado(EstadoPago estado) {
        this.estado = estado;
    }

    public String getReferenciaTransaccion() {
        return referenciaTransaccion;
    }

    public void setReferenciaTransaccion(String referenciaTransaccion) {
        this.referenciaTransaccion = referenciaTransaccion;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pago pago)) return false;
        return Objects.equals(idPago, pago.idPago);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPago);
    }

    @Override
    public String toString() {
        return "Pago #" + idPago + " - " + monto;
    }
}
