package com.hospital.observer;

import com.hospital.model.Cita;
import com.hospital.util.DateUtil;
import com.hospital.util.notificacion.NotificacionSender;

public class DoctorObserver implements CitaObserver {

    private final NotificacionSender sender;

    public DoctorObserver(NotificacionSender sender) {
        this.sender = sender;
    }

    @Override
    public void actualizar(Cita cita, TipoEventoCita evento) {
        String destinatario = cita.getMedico().getTelefono();
        String mensaje = switch (evento) {
            case NUEVA_CITA -> "Nueva cita con " + cita.getPaciente().getNombreCompleto()
                    + " el " + DateUtil.formatear(cita.getFechaHora());
            case CITA_MODIFICADA -> "Cita con " + cita.getPaciente().getNombreCompleto()
                    + " reprogramada para el " + DateUtil.formatear(cita.getFechaHora());
            case CITA_CANCELADA -> "Cita con " + cita.getPaciente().getNombreCompleto() + " fue cancelada";
        };
        sender.enviar(destinatario, mensaje);
    }
}
