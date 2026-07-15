package com.hospital.strategy;

import java.math.BigDecimal;

/**
 * Patron Strategy (Comportamiento).
 * <p>
 * Problema que resuelve: el costo final de una atencion depende del tipo de
 * seguro del paciente (Particular, ESSALUD, SIS, Seguro Privado), cada uno
 * con su propia formula de descuento/copago. Resolverlo con un
 * if/else-if encadenado en {@code PagoServiceImpl} violaria el Principio
 * Abierto/Cerrado (OCP): cada nuevo tipo de seguro obligaria a modificar ese
 * metodo.
 * <p>
 * Solucion: cada regla de calculo se encapsula en su propia clase que
 * implementa esta interfaz; {@link CalculadoraCosto} (el contexto) delega el
 * calculo a la estrategia vigente sin conocer los detalles de cada formula.
 */
public interface CalculoCostoStrategy {
    BigDecimal calcularCosto(BigDecimal montoBase);
}
