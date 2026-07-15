package com.hospital.observer;

import com.hospital.model.Cita;

import java.util.ArrayList;
import java.util.List;

/** Sujeto (Subject) concreto: mantiene la lista de observadores suscritos y los notifica. */
public class CitaNotificador implements CitaSubject {

    private final List<CitaObserver> observers = new ArrayList<>();

    @Override
    public void suscribir(CitaObserver observer) {
        observers.add(observer);
    }

    @Override
    public void desuscribir(CitaObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(Cita cita, TipoEventoCita evento) {
        for (CitaObserver observer : observers) {
            observer.actualizar(cita, evento);
        }
    }
}
