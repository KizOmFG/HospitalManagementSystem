package com.hospital.observer;

import com.hospital.model.Cita;

/**
 * Patron Observer (Comportamiento) - interfaz del observador.
 * <p>
 * Problema que resuelve: cuando se registra, modifica o cancela una cita,
 * varios interesados (paciente, medico, recepcionista) deben enterarse, pero
 * {@code CitaFacade} no deberia conocer los detalles de cada canal de
 * notificacion ni la lista completa de interesados de antemano.
 * <p>
 * Solucion: cada interesado se registra como observador ante
 * {@link CitaSubject}; cuando ocurre un evento, todos los observadores
 * suscritos son notificados automaticamente mediante {@link #actualizar}.
 */
public interface CitaObserver {
    void actualizar(Cita cita, TipoEventoCita evento);
}
