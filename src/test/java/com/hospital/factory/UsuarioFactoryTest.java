package com.hospital.factory;

import com.hospital.model.RolTipo;
import com.hospital.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Confirma que FactoryProvider despacha a la subclase correcta de
 * UsuarioFactory (Factory Method) y que el usuario resultante recibe el rol
 * esperado sin que el codigo cliente conozca las clases concretas.
 */
class UsuarioFactoryTest {

    private Usuario datosBase() {
        Usuario datos = new Usuario();
        datos.setNombre("Maria");
        datos.setApellido("Lopez");
        datos.setEmail("maria.lopez@hospital.com");
        datos.setUsername("mlopez");
        return datos;
    }

    @Test
    void crearUsuario_conRolAdministrador_devuelveUsuarioConEseRol() {
        Usuario usuario = FactoryProvider.obtenerFactory(RolTipo.ADMINISTRADOR).crearUsuario(datosBase(), "Clave123");
        assertEquals(RolTipo.ADMINISTRADOR, usuario.getRol());
    }

    @Test
    void crearUsuario_conRolDoctor_devuelveUsuarioConEseRol() {
        Usuario usuario = FactoryProvider.obtenerFactory(RolTipo.DOCTOR).crearUsuario(datosBase(), "Clave123");
        assertEquals(RolTipo.DOCTOR, usuario.getRol());
    }

    @Test
    void crearUsuario_conRolRecepcionista_devuelveUsuarioConEseRol() {
        Usuario usuario = FactoryProvider.obtenerFactory(RolTipo.RECEPCIONISTA).crearUsuario(datosBase(), "Clave123");
        assertEquals(RolTipo.RECEPCIONISTA, usuario.getRol());
    }

    @Test
    void crearUsuario_conRolPaciente_devuelveUsuarioConEseRol() {
        Usuario usuario = FactoryProvider.obtenerFactory(RolTipo.PACIENTE).crearUsuario(datosBase(), "Clave123");
        assertEquals(RolTipo.PACIENTE, usuario.getRol());
    }

    @Test
    void crearUsuario_hasheaLaContrasenaYNoLaAlmacenaEnTextoPlano() {
        Usuario usuario = FactoryProvider.obtenerFactory(RolTipo.PACIENTE).crearUsuario(datosBase(), "Clave123");
        assertNotEquals("Clave123", usuario.getPasswordHash());
    }
}
