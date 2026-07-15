package com.hospital.observer;

import com.hospital.model.Cita;
import com.hospital.util.DateUtil;
import com.hospital.util.notificacion.NotificacionSender;

public class PacienteObserver implements CitaObserver {

    private final NotificacionSender sender;

    public PacienteObserver(NotificacionSender sender) {
        this.sender = sender;
    }

    @Override
    public void actualizar(Cita cita, TipoEventoCita evento) {
        String destinatario = cita.getPaciente().getEmail();
        String mensaje = switch (evento) {
            case NUEVA_CITA -> "Su cita fue registrada para el " + DateUtil.formatear(cita.getFechaHora());
            case CITA_MODIFICADA -> "Su cita fue reprogramada para el " + DateUtil.formatear(cita.getFechaHora());
            case CITA_CANCELADA -> "Su cita del " + DateUtil.formatear(cita.getFechaHora()) + " fue cancelada";
        };
        sender.enviar(destinatario, mensaje);
    }
}
