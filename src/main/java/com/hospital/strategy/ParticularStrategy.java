package com.hospital.strategy;

import java.math.BigDecimal;

/** Paciente particular: paga el 100% del monto base, sin descuentos. */
public class ParticularStrategy implements CalculoCostoStrategy {

    @Override
    public BigDecimal calcularCosto(BigDecimal montoBase) {
        return montoBase;
    }
}
