# Strategy — `CalculadoraCosto`

**Categoria:** Comportamiento

## Problema

El costo final de una atencion depende del tipo de seguro del paciente:

- **Particular:** paga el 100% del monto base.
- **ESSALUD:** copago del 20%.
- **SIS:** atencion subvencionada, costo 0.
- **Seguro Privado:** copago del 30%.

Resolver esto con un `if/else if` encadenado dentro de `PagoServiceImpl`
mezclaria 4 formulas de negocio distintas en un solo metodo, y agregar un
quinto tipo de seguro (por ejemplo, un convenio corporativo) obligaria a
tocar ese metodo ya probado.

## Solucion

Cada formula se encapsula en su propia clase que implementa
[`CalculoCostoStrategy`](../../src/main/java/com/hospital/strategy/CalculoCostoStrategy.java)
(`ParticularStrategy`, `EssaludStrategy`, `SisStrategy`,
`SeguroPrivadoStrategy`).
[`CalculadoraCosto`](../../src/main/java/com/hospital/strategy/CalculadoraCosto.java)
es el contexto: recibe el `TipoSeguro` del paciente y delega el calculo a
la estrategia registrada para ese tipo, sin conocer la formula concreta.

## Diagrama de clases

```mermaid
classDiagram
    class CalculoCostoStrategy {
        <<interface>>
        +calcularCosto(montoBase) BigDecimal
    }
    class ParticularStrategy
    class EssaludStrategy
    class SisStrategy
    class SeguroPrivadoStrategy
    class CalculadoraCosto {
        -Map~TipoSeguro, CalculoCostoStrategy~ estrategias
        +calcular(TipoSeguro, montoBase) BigDecimal
    }
    class PagoServiceImpl

    CalculoCostoStrategy <|.. ParticularStrategy
    CalculoCostoStrategy <|.. EssaludStrategy
    CalculoCostoStrategy <|.. SisStrategy
    CalculoCostoStrategy <|.. SeguroPrivadoStrategy
    CalculadoraCosto --> CalculoCostoStrategy : delega en
    PagoServiceImpl --> CalculadoraCosto : usa
```

## Evidencia en el codigo

- Interfaz: [`strategy/CalculoCostoStrategy.java`](../../src/main/java/com/hospital/strategy/CalculoCostoStrategy.java)
- Contexto: [`strategy/CalculadoraCosto.java`](../../src/main/java/com/hospital/strategy/CalculadoraCosto.java)
- Consumidor: [`service/PagoServiceImpl.java`](../../src/main/java/com/hospital/service/PagoServiceImpl.java)
- Pruebas parametrizadas (una por tipo de seguro): [`strategy/CalculadoraCostoTest.java`](../../src/test/java/com/hospital/strategy/CalculadoraCostoTest.java)

## Que mejora en el proyecto

Agregar un tipo de seguro nuevo es una clase nueva + una entrada en el mapa
de `CalculadoraCosto`; `PagoServiceImpl` nunca cambia (OCP).
