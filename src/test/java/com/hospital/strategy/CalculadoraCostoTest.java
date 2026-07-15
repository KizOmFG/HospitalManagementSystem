package com.hospital.strategy;

import com.hospital.model.TipoSeguro;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Un solo caso de prueba por cada TipoSeguro demuestra que CalculadoraCosto
 * (el contexto del patron Strategy) delega correctamente en la estrategia
 * registrada para cada tipo de seguro.
 */
class CalculadoraCostoTest {

    private final CalculadoraCosto calculadoraCosto = new CalculadoraCosto();

    static Stream<Arguments> casos() {
        BigDecimal montoBase = new BigDecimal("100.00");
        return Stream.of(
                Arguments.of(TipoSeguro.PARTICULAR, montoBase, new BigDecimal("100.00")),
                Arguments.of(TipoSeguro.ESSALUD, montoBase, new BigDecimal("20.00")),
                Arguments.of(TipoSeguro.SIS, montoBase, BigDecimal.ZERO),
                Arguments.of(TipoSeguro.SEGURO_PRIVADO, montoBase, new BigDecimal("30.00"))
        );
    }

    @ParameterizedTest
    @MethodSource("casos")
    void calcular_segunTipoSeguro_aplicaLaEstrategiaCorrecta(TipoSeguro tipoSeguro, BigDecimal montoBase, BigDecimal esperado) {
        BigDecimal resultado = calculadoraCosto.calcular(tipoSeguro, montoBase);
        assertEquals(0, esperado.compareTo(resultado), "Costo incorrecto para " + tipoSeguro);
    }
}
