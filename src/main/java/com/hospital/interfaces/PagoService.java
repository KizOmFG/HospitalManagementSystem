package com.hospital.interfaces;

import com.hospital.model.Pago;

import java.util.List;

public interface PagoService extends CrudService<Pago, Integer> {
    Pago registrarPago(Pago pago);

    List<Pago> listarPorPaciente(Integer idPaciente);
}
