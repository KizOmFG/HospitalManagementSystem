# Diagrama de Secuencia — Registrar Cita

Ver tambien [`docs/patterns/facade.md`](../patterns/facade.md), que incluye
este mismo diagrama como evidencia del patron Facade.

```mermaid
sequenceDiagram
    actor Recepcionista
    participant Vista as CitaPanel
    participant Ctrl as CitaController
    participant Facade as CitaFacade
    participant PacSvc as PacienteService
    participant MedSvc as MedicoService
    participant CitaSvc as CitaService
    participant Notif as CitaNotificador

    Recepcionista->>Vista: Click "Nueva Cita"
    Vista->>Ctrl: registrarCita(idPaciente, idMedico, fecha, motivo)
    Ctrl->>Facade: registrarCita(...)
    Facade->>PacSvc: obtenerPorId(idPaciente)
    PacSvc-->>Facade: Paciente
    Facade->>MedSvc: obtenerPorId(idMedico)
    MedSvc-->>Facade: Medico
    Facade->>CitaSvc: estaDisponible(idMedico, fecha)
    alt horario libre
        CitaSvc-->>Facade: true
        Facade->>CitaSvc: crear(cita)
        CitaSvc-->>Facade: cita guardada
        Facade->>Notif: notificarObservers(cita, NUEVA_CITA)
        Notif-->>Facade: ok
        Facade-->>Ctrl: cita registrada
        Ctrl-->>Vista: refrescar tabla
    else horario ocupado
        CitaSvc-->>Facade: false
        Facade-->>Ctrl: ValidationException
        Ctrl-->>Vista: mostrar error
    end
```
