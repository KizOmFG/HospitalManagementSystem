package com.hospital.factory;

import com.hospital.model.RolTipo;

import java.util.EnumMap;
import java.util.Map;

/**
 * Registro que asocia cada {@link RolTipo} con su {@link UsuarioFactory}.
 * Agregar un nuevo rol = agregar una entrada aqui y una nueva subclase de
 * UsuarioFactory; ningun servicio que use este provider necesita modificarse
 * (OCP).
 */
public final class FactoryProvider {

    private static final Map<RolTipo, UsuarioFactory> FACTORIES = new EnumMap<>(RolTipo.class);

    static {
        FACTORIES.put(RolTipo.ADMINISTRADOR, new AdministradorFactory());
        FACTORIES.put(RolTipo.DOCTOR, new DoctorFactory());
        FACTORIES.put(RolTipo.RECEPCIONISTA, new RecepcionistaFactory());
        FACTORIES.put(RolTipo.PACIENTE, new PacienteFactory());
    }

    private FactoryProvider() {
    }

    public static UsuarioFactory obtenerFactory(RolTipo rol) {
        UsuarioFactory factory = FACTORIES.get(rol);
        if (factory == null) {
            throw new IllegalArgumentException("No existe una factory registrada para el rol: " + rol);
        }
        return factory;
    }
}
