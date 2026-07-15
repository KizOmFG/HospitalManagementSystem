package com.hospital.util.notificacion;

public class WhatsAppNotificacionSender implements NotificacionSender {

    @Override
    public void enviar(String destinatario, String mensaje) {
        // Simulacion: en un entorno real aqui se integraria la API de WhatsApp Business.
        System.out.println("[WHATSAPP] Para: " + destinatario + " | Mensaje: " + mensaje);
    }
}
