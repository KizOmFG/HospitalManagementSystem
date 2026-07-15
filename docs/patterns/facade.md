# Facade — `CitaFacade`

**Categoria:** Estructural

## Problema

Registrar una cita no es una sola operacion: hay que buscar al paciente,
buscar al medico, validar que el horario este libre, guardar la cita,
dejar la agenda del medico actualizada y avisar a los interesados
(paciente, medico, recepcionista). Si `CitaController` (o directamente la
vista) tuviera que llamar a `PacienteService`, `MedicoService`,
`CitaService` y el mecanismo de notificaciones en el orden correcto, la
vista quedaria acoplada a la logica interna del modulo y ese orden se
repetiria (con riesgo de errores) en cada lugar que registre una cita.

## Solucion

[`CitaFacade`](../../src/main/java/com/hospital/facade/CitaFacade.java)
expone 3 metodos simples — `registrarCita`, `modificarCita`,
`cancelarCita` — que internamente coordinan los subsistemas en el orden
correcto. `CitaController` solo conoce la fachada.

## Diagrama de secuencia (registrar cita)

```mermaid
sequenceDiagram
    actor Recepcionista
    participant Vista as CitaPanel
    participant Ctrl as CitaController
    participant Facade as CitaFacade
    participant PacSvc as PacienteService
    participant MedSvc as MedicoService
    participant CitaSvc as CitaService
    participant Notif as CitaNotificador (Observer)

    Recepcionista->>Vista: Nueva Cita
    Vista->>Ctrl: registrarCita(idPaciente, idMedico, fecha, motivo)
    Ctrl->>Facade: registrarCita(...)
    Facade->>PacSvc: obtenerPorId(idPaciente)
    PacSvc-->>Facade: Paciente
    Facade->>MedSvc: obtenerPorId(idMedico)
    MedSvc-->>Facade: Medico
    Facade->>CitaSvc: estaDisponible(idMedico, fecha)
    CitaSvc-->>Facade: true
    Facade->>CitaSvc: crear(cita)
    CitaSvc-->>Facade: cita guardada
    Facade->>Notif: notificarObservers(cita, NUEVA_CITA)
    Notif-->>Facade: (Paciente/Doctor/Recepcionista notificados)
    Facade-->>Ctrl: cita registrada
    Ctrl-->>Vista: cita registrada
```

## Evidencia en el codigo

- [`facade/CitaFacade.java`](../../src/main/java/com/hospital/facade/CitaFacade.java)
- Consumidor unico: [`controller/CitaController.java`](../../src/main/java/com/hospital/controller/CitaController.java)
- Pruebas (verifican el orden con `Mockito.inOrder`): [`facade/CitaFacadeTest.java`](../../src/test/java/com/hospital/facade/CitaFacadeTest.java)

## Nota sobre "actualizar agenda"

En este modelo de datos la agenda de un medico es, simplemente, la
coleccion de citas que tiene asociadas; no existe una tabla de agenda
separada, por lo que el paso "guardar" ya deja la agenda actualizada.

## Que mejora en el proyecto

`CitaController` (y por lo tanto la vista) queda desacoplado de la
orquestacion interna: si mañana se agrega un paso mas al flujo (por
ejemplo, verificar cupos de sala), solo se modifica `CitaFacade`.
