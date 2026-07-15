package com.hospital.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Afiliado ESSALUD: copago del 20% del monto base. */
public class EssaludStrategy implements CalculoCostoStrategy {

    private static final BigDecimal PORCENTAJE_COPAGO = new BigDecimal("0.20");

    @Override
    public BigDecimal calcularCosto(BigDecimal montoBase) {
        return montoBase.multiply(PORCENTAJE_COPAGO).setScale(2, RoundingMode.HALF_UP);
    }
}
