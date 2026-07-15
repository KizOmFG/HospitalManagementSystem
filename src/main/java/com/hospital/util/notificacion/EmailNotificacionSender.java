package com.hospital.util.notificacion;

public class EmailNotificacionSender implements NotificacionSender {

    @Override
    public void enviar(String destinatario, String mensaje) {
        // Simulacion: en un entorno real aqui se integraria una API SMTP (p.ej. JavaMail).
        System.out.println("[EMAIL] Para: " + destinatario + " | Mensaje: " + mensaje);
    }
}
