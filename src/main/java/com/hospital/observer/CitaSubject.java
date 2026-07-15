package com.hospital.observer;

import com.hospital.model.Cita;

public interface CitaSubject {
    void suscribir(CitaObserver observer);

    void desuscribir(CitaObserver observer);

    void notificarObservers(Cita cita, TipoEventoCita evento);
}
