package com.hospital.observer;

import com.hospital.model.Cita;
import com.hospital.util.DateUtil;
import com.hospital.util.notificacion.NotificacionSender;

public class RecepcionistaObserver implements CitaObserver {

    private static final String BANDEJA_RECEPCION = "recepcion@hospital.com";

    private final NotificacionSender sender;

    public RecepcionistaObserver(NotificacionSender sender) {
        this.sender = sender;
    }

    @Override
    public void actualizar(Cita cita, TipoEventoCita evento) {
        String mensaje = evento + ": " + cita.getPaciente().getNombreCompleto()
                + " con Dr(a). " + cita.getMedico().getNombreCompleto()
                + " el " + DateUtil.formatear(cita.getFechaHora());
        sender.enviar(BANDEJA_RECEPCION, mensaje);
    }
}
