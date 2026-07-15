package com.hospital.util.notificacion;

public class SmsNotificacionSender implements NotificacionSender {

    @Override
    public void enviar(String destinatario, String mensaje) {
        // Simulacion: en un entorno real aqui se integraria una pasarela SMS.
        System.out.println("[SMS] Para: " + destinatario + " | Mensaje: " + mensaje);
    }
}
