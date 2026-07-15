# Observer — Notificaciones de citas

**Categoria:** Comportamiento

## Problema

Cuando se registra, modifica o cancela una cita, tres interesados distintos
deben enterarse: el paciente, el medico y la recepcion. `CitaFacade` no
deberia tener que conocer la lista completa de interesados ni los detalles
de cada canal de notificacion (email, SMS, WhatsApp): si mañana se agrega
un cuarto interesado (por ejemplo, un supervisor de turno), no deberia ser
necesario modificar el codigo de registro de citas.

## Solucion

[`CitaSubject`](../../src/main/java/com/hospital/observer/CitaSubject.java)
define `suscribir`/`desuscribir`/`notificarObservers`;
[`CitaNotificador`](../../src/main/java/com/hospital/observer/CitaNotificador.java)
es el sujeto concreto que mantiene la lista de observadores. Cada
interesado implementa
[`CitaObserver`](../../src/main/java/com/hospital/observer/CitaObserver.java)
(`PacienteObserver`, `DoctorObserver`, `RecepcionistaObserver`) y recibe un
[`NotificacionSender`](../../src/main/java/com/hospital/util/notificacion/NotificacionSender.java)
por constructor (Email, SMS o WhatsApp indistintamente — ver ISP en
[`solid.md`](solid.md)). Cuando `CitaFacade` termina de guardar una cita,
llama a `citaNotificador.notificarObservers(cita, evento)` y los 3
observadores reaccionan automaticamente.

## Diagrama de clases

```mermaid
classDiagram
    class CitaSubject {
        <<interface>>
        +suscribir(CitaObserver)
        +desuscribir(CitaObserver)
        +notificarObservers(Cita, TipoEventoCita)
    }
    class CitaNotificador {
        -List~CitaObserver~ observers
    }
    class CitaObserver {
        <<interface>>
        +actualizar(Cita, TipoEventoCita)
    }
    class PacienteObserver
    class DoctorObserver
    class RecepcionistaObserver
    class NotificacionSender {
        <<interface>>
        +enviar(destinatario, mensaje)
    }

    CitaSubject <|.. CitaNotificador
    CitaObserver <|.. PacienteObserver
    CitaObserver <|.. DoctorObserver
    CitaObserver <|.. RecepcionistaObserver
    CitaNotificador o--> CitaObserver : suscritos
    PacienteObserver --> NotificacionSender
    DoctorObserver --> NotificacionSender
    RecepcionistaObserver --> NotificacionSender
```

## Evidencia en el codigo

- Contratos: [`observer/CitaSubject.java`](../../src/main/java/com/hospital/observer/CitaSubject.java), [`observer/CitaObserver.java`](../../src/main/java/com/hospital/observer/CitaObserver.java)
- Sujeto concreto: [`observer/CitaNotificador.java`](../../src/main/java/com/hospital/observer/CitaNotificador.java)
- Observadores concretos: [`observer/PacienteObserver.java`](../../src/main/java/com/hospital/observer/PacienteObserver.java) y los otros 2 en el mismo paquete
- Suscripcion (composition root): [`app/Main.java`](../../src/main/java/com/hospital/app/Main.java)
- Disparo del evento: [`facade/CitaFacade.java`](../../src/main/java/com/hospital/facade/CitaFacade.java)
- Pruebas: [`facade/CitaFacadeTest.java`](../../src/test/java/com/hospital/facade/CitaFacadeTest.java) (verifica que se notifique tras registrar/cancelar)

## Que mejora en el proyecto

`CitaFacade` queda desacoplado de "quienes" se notifican y "como"; agregar
o quitar un interesado es agregar/quitar una suscripcion en `Main.java`, sin
tocar la logica de registro de citas.
