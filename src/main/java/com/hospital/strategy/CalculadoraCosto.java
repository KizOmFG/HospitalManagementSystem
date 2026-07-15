package com.hospital.strategy;

import com.hospital.model.TipoSeguro;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

/**
 * Contexto del patron Strategy: selecciona la estrategia adecuada segun el
 * {@link TipoSeguro} del paciente y delega el calculo. Agregar un nuevo tipo
 * de seguro implica registrar una nueva estrategia aqui, sin modificar la
 * logica de calculo existente (OCP).
 */
public class CalculadoraCosto {

    private static final Map<TipoSeguro, CalculoCostoStrategy> ESTRATEGIAS = new EnumMap<>(TipoSeguro.class);

    static {
        ESTRATEGIAS.put(TipoSeguro.PARTICULAR, new ParticularStrategy());
        ESTRATEGIAS.put(TipoSeguro.ESSALUD, new EssaludStrategy());
        ESTRATEGIAS.put(TipoSeguro.SIS, new SisStrategy());
        ESTRATEGIAS.put(TipoSeguro.SEGURO_PRIVADO, new SeguroPrivadoStrategy());
    }

    public BigDecimal calcular(TipoSeguro tipoSeguro, BigDecimal montoBase) {
        CalculoCostoStrategy estrategia = ESTRATEGIAS.get(tipoSeguro);
        if (estrategia == null) {
            throw new IllegalArgumentException("No existe estrategia de costo para: " + tipoSeguro);
        }
        return estrategia.calcularCosto(montoBase);
    }
}
