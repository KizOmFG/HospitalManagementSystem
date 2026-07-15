# Adapter — `PaymentProcessor` + adaptadores de pago

**Categoria:** Estructural

## Problema

El hospital debe aceptar pagos con Visa, Mastercard, Yape y Plin. En este
proyecto cada pasarela se simula con un cliente (`adapter.gateway.*`) que
representa un SDK propietario, y a proposito cada uno tiene una firma de
metodo distinta e incompatible:

| Gateway (adaptee) | Metodo | Forma de la respuesta |
|---|---|---|
| `VisaGatewayClient` | `chargeCard(double amount, String cardRef)` | `VisaChargeResponse(transactionId, approved)` |
| `MastercardGatewayClient` | `authorizeAndCapture(String merchantRef, long amountCents)` | `MastercardResult(authCode, status: "OK"/"DECLINED")` |
| `YapeApiClient` | `sendPaymentRequest(String phoneNumber, double soles)` | `YapeResponse(operationCode, success)` |
| `PlinApiClient` | `pay(String alias, double monto)` | `PlinResponse(code, ok)` |

Si `PagoServiceImpl` tuviera que hablar directamente con estos 4 clientes,
necesitaria un `if/else` por metodo de pago y conocer 4 formas distintas de
leer una respuesta.

## Solucion

Se define una interfaz objetivo unica,
[`PaymentProcessor`](../../src/main/java/com/hospital/adapter/PaymentProcessor.java)
(`procesarPago(monto, referencia) -> ResultadoPago`), y 4 adaptadores
(`VisaPaymentAdapter`, `MastercardPaymentAdapter`, `YapePaymentAdapter`,
`PlinPaymentAdapter`) que traducen cada gateway hacia esa interfaz comun.
[`PaymentProcessorFactory`](../../src/main/java/com/hospital/adapter/PaymentProcessorFactory.java)
entrega el adaptador correcto segun el `MetodoPago` elegido.

## Diagrama de clases

```mermaid
classDiagram
    class PaymentProcessor {
        <<interface>>
        +procesarPago(monto, referencia) ResultadoPago
    }
    class VisaPaymentAdapter
    class MastercardPaymentAdapter
    class YapePaymentAdapter
    class PlinPaymentAdapter
    class VisaGatewayClient
    class MastercardGatewayClient
    class YapeApiClient
    class PlinApiClient
    class PaymentProcessorFactory {
        +obtenerProcesador(MetodoPago) PaymentProcessor
    }
    class PagoServiceImpl

    PaymentProcessor <|.. VisaPaymentAdapter
    PaymentProcessor <|.. MastercardPaymentAdapter
    PaymentProcessor <|.. YapePaymentAdapter
    PaymentProcessor <|.. PlinPaymentAdapter
    VisaPaymentAdapter --> VisaGatewayClient : envuelve
    MastercardPaymentAdapter --> MastercardGatewayClient : envuelve
    YapePaymentAdapter --> YapeApiClient : envuelve
    PlinPaymentAdapter --> PlinApiClient : envuelve
    PagoServiceImpl --> PaymentProcessorFactory : usa
    PaymentProcessorFactory ..> PaymentProcessor : entrega
```

## Evidencia en el codigo

- Interfaz objetivo: [`adapter/PaymentProcessor.java`](../../src/main/java/com/hospital/adapter/PaymentProcessor.java)
- Adaptadores: [`adapter/VisaPaymentAdapter.java`](../../src/main/java/com/hospital/adapter/VisaPaymentAdapter.java) y los otros 3 en el mismo paquete
- Adaptees simulados: [`adapter/gateway/`](../../src/main/java/com/hospital/adapter/gateway)
- Consumidor: [`service/PagoServiceImpl.java`](../../src/main/java/com/hospital/service/PagoServiceImpl.java)
- Pruebas: [`adapter/PaymentAdapterTest.java`](../../src/test/java/com/hospital/adapter/PaymentAdapterTest.java)

## Que mejora en el proyecto

`PagoServiceImpl` solo conoce `PaymentProcessor`; agregar una quinta
pasarela de pago es una clase adaptadora nueva + una entrada en la factory,
sin tocar el servicio (OCP) y siendo cualquiera de los 4 adaptadores
intercambiable sin romper el contrato (LSP).
