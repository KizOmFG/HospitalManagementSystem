# Diagrama de Casos de Uso

Mermaid no tiene un tipo nativo de diagrama de casos de uso; se representa
como flowchart (actores como nodos rectangulares, casos de uso como nodos
redondeados) mas la tabla de referencia.

```mermaid
flowchart LR
    Admin([Administrador])
    Doctor([Doctor])
    Recep([Recepcionista])
    Paciente([Paciente])

    Admin --> UC1(Gestionar Usuarios y Roles)
    Admin --> UC2(Gestionar Especialidades)
    Admin --> UC3(Ver Reportes)

    Recep --> UC4(Registrar Paciente)
    Recep --> UC5(Registrar Cita)
    Recep --> UC6(Registrar Pago)
    Recep --> UC7(Gestionar Farmacia)

    Doctor --> UC8(Ver Agenda de Citas)
    Doctor --> UC9(Registrar Historia Clinica)

    Paciente --> UC10(Consultar sus Citas)
```

## Tabla de actores y casos de uso

| Actor | Casos de uso principales |
|---|---|
| Administrador | Gestionar usuarios/roles, especialidades, ver todos los reportes |
| Recepcionista | Registrar/editar pacientes, registrar/modificar/cancelar citas, registrar pagos, gestionar inventario de farmacia |
| Doctor | Ver su agenda de citas, registrar diagnostico/tratamiento (historia clinica) |
| Paciente | Consultar sus propias citas e historial (alcance de datos, no una pantalla dedicada en esta version de escritorio) |
