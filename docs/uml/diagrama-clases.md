# Diagrama de Clases — Modelo de Dominio

```mermaid
classDiagram
    class Usuario {
        Integer idUsuario
        String nombre
        String apellido
        String email
        String username
        String passwordHash
        RolTipo rol
        boolean activo
    }
    class Paciente {
        Integer idPaciente
        String dni
        String nombre
        String apellido
        TipoSeguro tipoSeguro
    }
    class Medico {
        Integer idMedico
        String nombre
        String colegiatura
        LocalTime horarioInicio
        LocalTime horarioFin
    }
    class Especialidad {
        Integer idEspecialidad
        String nombre
    }
    class Cita {
        Integer idCita
        LocalDateTime fechaHora
        EstadoCita estado
        String motivo
    }
    class HistoriaClinica {
        Integer idHistoria
        String diagnostico
        String tratamiento
        String observaciones
    }
    class Medicamento {
        Integer idMedicamento
        String nombre
        int stock
        BigDecimal precioUnitario
    }
    class Pago {
        Integer idPago
        BigDecimal monto
        MetodoPago metodoPago
        TipoSeguro tipoSeguroAplicado
        EstadoPago estado
    }
    class Auditoria {
        Integer idAuditoria
        String accion
        String entidadAfectada
    }

    Paciente "0..1" --> "0..1" Usuario
    Medico "0..1" --> "0..1" Usuario
    Medico "1" --> "1" Especialidad
    Cita "1" --> "1" Paciente
    Cita "1" --> "1" Medico
    HistoriaClinica "1" --> "1" Cita
    Pago "1" --> "1" Paciente
    Pago "0..1" --> "0..1" Cita
    Auditoria "0..1" --> "0..1" Usuario
```
