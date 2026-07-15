# Diagrama de Secuencia — Registrar Pago

```mermaid
sequenceDiagram
    actor Recepcionista
    participant Vista as PagoPanel
    participant Ctrl as PagoController
    participant Svc as PagoServiceImpl
    participant Strat as CalculadoraCosto
    participant Fact as PaymentProcessorFactory
    participant Adapter as "*PaymentAdapter"
    participant Gateway as "*GatewayClient (simulado)"

    Recepcionista->>Vista: Registrar Pago (paciente, monto base, metodo, seguro)
    Vista->>Ctrl: registrarPago(pago)
    Ctrl->>Svc: registrarPago(pago)
    Svc->>Strat: calcular(tipoSeguro, montoBase)
    Strat-->>Svc: montoFinal
    Svc->>Fact: obtenerProcesador(metodoPago)
    Fact-->>Svc: PaymentProcessor concreto
    Svc->>Adapter: procesarPago(montoFinal, referencia)
    Adapter->>Gateway: llamada especifica del SDK simulado
    Gateway-->>Adapter: respuesta especifica del SDK
    Adapter-->>Svc: ResultadoPago (unificado)
    alt pago exitoso
        Svc->>Svc: pago.estado = PAGADO
        Svc-->>Ctrl: pago guardado
        Ctrl-->>Vista: mostrar monto final
    else pago rechazado
        Svc-->>Ctrl: PaymentProcessingException
        Ctrl-->>Vista: mostrar error
    end
```
