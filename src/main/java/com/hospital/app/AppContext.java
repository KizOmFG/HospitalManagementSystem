package com.hospital.app;

import com.hospital.controller.*;

/**
 * Contenedor simple de los controladores ya construidos por {@link Main}
 * (composicion manual, sin framework de inyeccion de dependencias). Se pasa
 * de vista en vista para que cada pantalla acceda solo a los controladores
 * que necesita, sin que {@code Main} tenga que exponer variables sueltas.
 */
public record AppContext(
        LoginController loginController,
        PacienteController pacienteController,
        MedicoController medicoController,
        EspecialidadController especialidadController,
        CitaController citaController,
        HistoriaClinicaController historiaClinicaController,
        MedicamentoController medicamentoController,
        PagoController pagoController,
        ReporteController reporteController) {
}
