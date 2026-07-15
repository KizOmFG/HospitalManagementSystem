package com.hospital.controller;

import com.hospital.interfaces.PagoService;
import com.hospital.model.Pago;

import java.util.List;

public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    public Pago registrarPago(Pago pago) {
        return pagoService.registrarPago(pago);
    }

    public List<Pago> listarTodos() {
        return pagoService.listarTodos();
    }

    public List<Pago> listarPorPaciente(Integer idPaciente) {
        return pagoService.listarPorPaciente(idPaciente);
    }
}
