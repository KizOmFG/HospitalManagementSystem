# Modelo Entidad-Relacion

Corresponde al esquema real en [`database/hospital.sql`](../../database/hospital.sql).

```mermaid
erDiagram
    ROLES ||--o{ USUARIOS : tiene
    USUARIOS ||--o| PACIENTES : "opcional"
    USUARIOS ||--o| MEDICOS : "opcional"
    ESPECIALIDADES ||--o{ MEDICOS : agrupa
    PACIENTES ||--o{ CITAS : agenda
    MEDICOS ||--o{ CITAS : atiende
    CITAS ||--o| HISTORIAS_CLINICAS : genera
    PACIENTES ||--o{ PAGOS : realiza
    CITAS ||--o| PAGOS : "opcional"
    USUARIOS ||--o{ AUDITORIA : genera

    ROLES {
        int id_rol PK
        string nombre_rol
    }
    USUARIOS {
        int id_usuario PK
        string username
        string password_hash
        int id_rol FK
    }
    PACIENTES {
        int id_paciente PK
        string dni
        string tipo_seguro
        int id_usuario FK
    }
    MEDICOS {
        int id_medico PK
        string colegiatura
        int id_especialidad FK
        int id_usuario FK
    }
    ESPECIALIDADES {
        int id_especialidad PK
        string nombre
    }
    CITAS {
        int id_cita PK
        int id_paciente FK
        int id_medico FK
        datetime fecha_hora
        string estado
    }
    HISTORIAS_CLINICAS {
        int id_historia PK
        int id_cita FK
        string diagnostico
    }
    MEDICAMENTOS {
        int id_medicamento PK
        string nombre
        int stock
    }
    PAGOS {
        int id_pago PK
        int id_paciente FK
        int id_cita FK
        decimal monto
        string metodo_pago
    }
    AUDITORIA {
        int id_auditoria PK
        int id_usuario FK
        string accion
    }
```

## Vistas de reporte (`database/views.sql`)

| Vista | Uso |
|---|---|
| `vw_citas_detalle` | Reporte de Citas (join citas+pacientes+medicos+especialidades) |
| `vw_pagos_detalle` | Detalle de pagos con datos del paciente |
| `vw_ingresos_por_mes` | Reporte de Ingresos, agrupado por año/mes/metodo de pago |
| `vw_historias_detalle` | Historial clinico con datos de cita/paciente/medico |
| `vw_medicamentos_stock_bajo` | Alerta de Farmacia (stock < 10) |
| `vw_medicos_detalle` | Reporte de Medicos con total de citas atendidas |
