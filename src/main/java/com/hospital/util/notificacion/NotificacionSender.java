package com.hospital.util.notificacion;

/**
 * Interfaz pequena y especializada (Principio de Segregacion de Interfaces -
 * ISP): solo declara la operacion que un canal de notificacion realmente
 * necesita. Evita una interfaz "gorda" tipo Notificador con metodos que
 * algunos canales no usarian (por ejemplo, adjuntar archivos solo aplica a
 * Email, no a SMS/WhatsApp).
 */
public interface NotificacionSender {
    void enviar(String destinatario, String mensaje);
}
