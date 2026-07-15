package com.hospital.strategy;

import java.math.BigDecimal;

/** Afiliado SIS: atencion totalmente subvencionada, sin costo para el paciente. */
public class SisStrategy implements CalculoCostoStrategy {

    @Override
    public BigDecimal calcularCosto(BigDecimal montoBase) {
        return BigDecimal.ZERO;
    }
}
