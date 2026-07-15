package com.hospital.factory;

import com.hospital.model.RolTipo;
import com.hospital.model.Usuario;
import com.hospital.util.PasswordUtil;

import java.time.LocalDateTime;

/**
 * Patron Factory Method (Creacional).
 * <p>
 * Problema que resuelve: el sistema necesita crear distintos tipos de
 * usuario (Administrador, Doctor, Recepcionista, Paciente) que comparten
 * campos comunes (nombre, email, password) pero difieren en el rol asignado
 * y, potencialmente, en reglas de creacion especificas por rol.
 * <p>
 * Solucion: esta clase abstracta define el metodo plantilla
 * {@link #crearUsuario(Usuario, String)} con los pasos comunes, delegando a
 * {@link #obtenerRol()} (metodo factory) la decision de que rol concreto
 * construir. Agregar un quinto rol solo requiere una nueva subclase, sin
 * tocar el codigo existente (Principio Abierto/Cerrado - OCP).
 */
public abstract class UsuarioFactory {

    public Usuario crearUsuario(Usuario datos, String passwordPlano) {
        Usuario usuario = new Usuario();
        usuario.setNombre(datos.getNombre());
        usuario.setApellido(datos.getApellido());
        usuario.setEmail(datos.getEmail());
        usuario.setUsername(datos.getUsername());
        usuario.setPasswordHash(PasswordUtil.hash(passwordPlano));
        usuario.setRol(obtenerRol());
        usuario.setActivo(true);
        usuario.setFechaCreacion(LocalDateTime.now());
        return usuario;
    }

    protected abstract RolTipo obtenerRol();
}
