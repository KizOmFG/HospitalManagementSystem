package com.hospital.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Seguro privado: copago del 30% del monto base. */
public class SeguroPrivadoStrategy implements CalculoCostoStrategy {

    private static final BigDecimal PORCENTAJE_COPAGO = new BigDecimal("0.30");

    @Override
    public BigDecimal calcularCosto(BigDecimal montoBase) {
        return montoBase.multiply(PORCENTAJE_COPAGO).setScale(2, RoundingMode.HALF_UP);
    }
}
