package com.hospital.service;

import com.hospital.exception.AuthenticationException;
import com.hospital.exception.DuplicateEntityException;
import com.hospital.exception.EntityNotFoundException;
import com.hospital.exception.ValidationException;
import com.hospital.factory.FactoryProvider;
import com.hospital.factory.UsuarioFactory;
import com.hospital.interfaces.AuditoriaService;
import com.hospital.interfaces.UsuarioRepository;
import com.hospital.interfaces.UsuarioService;
import com.hospital.model.RolTipo;
import com.hospital.model.Usuario;
import com.hospital.util.PasswordUtil;
import com.hospital.util.ValidationUtil;

import java.util.ArrayList;
import java.util.List;

public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final AuditoriaService auditoriaService;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, AuditoriaService auditoriaService) {
        this.usuarioRepository = usuarioRepository;
        this.auditoriaService = auditoriaService;
    }

    @Override
    public Usuario login(String username, String password) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new AuthenticationException("Usuario o contrasena incorrectos."));
        if (!usuario.isActivo()) {
            throw new AuthenticationException("El usuario esta inactivo. Contacte al administrador.");
        }
        if (!PasswordUtil.verifica(password, usuario.getPasswordHash())) {
            throw new AuthenticationException("Usuario o contrasena incorrectos.");
        }
        auditoriaService.registrar(usuario.getIdUsuario(), "LOGIN", "Usuario", usuario.getIdUsuario(),
                "Inicio de sesion exitoso");
        return usuario;
    }

    @Override
    public Usuario registrar(RolTipo rolTipo, Usuario datos, String passwordPlano) {
        validarDatosBasicos(datos, passwordPlano);
        usuarioRepository.findByUsername(datos.getUsername()).ifPresent(u -> {
            throw new DuplicateEntityException("username", datos.getUsername());
        });
        usuarioRepository.findByEmail(datos.getEmail()).ifPresent(u -> {
            throw new DuplicateEntityException("email", datos.getEmail());
        });

        UsuarioFactory factory = FactoryProvider.obtenerFactory(rolTipo);
        Usuario nuevoUsuario = factory.crearUsuario(datos, passwordPlano);
        Usuario usuarioGuardado = usuarioRepository.save(nuevoUsuario);
        auditoriaService.registrar(usuarioGuardado.getIdUsuario(), "REGISTRO", "Usuario",
                usuarioGuardado.getIdUsuario(), "Nuevo usuario con rol " + rolTipo);
        return usuarioGuardado;
    }

    @Override
    public Usuario crear(Usuario entidad) {
        throw new UnsupportedOperationException("Use registrar(RolTipo, Usuario, String) para crear usuarios.");
    }

    @Override
    public Usuario actualizar(Integer id, Usuario entidad) {
        obtenerPorId(id);
        entidad.setIdUsuario(id);
        return usuarioRepository.update(entidad);
    }

    @Override
    public void eliminar(Integer id) {
        obtenerPorId(id);
        usuarioRepository.deleteById(id);
    }

    @Override
    public Usuario obtenerPorId(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario", id));
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarioRepository.findAll());
    }

    private void validarDatosBasicos(Usuario datos, String passwordPlano) {
        List<String> errores = new ArrayList<>();
        if (ValidationUtil.esVacio(datos.getNombre())) errores.add("El nombre es obligatorio.");
        if (ValidationUtil.esVacio(datos.getApellido())) errores.add("El apellido es obligatorio.");
        if (ValidationUtil.esVacio(datos.getUsername())) errores.add("El username es obligatorio.");
        if (!ValidationUtil.esEmailValido(datos.getEmail())) errores.add("El email no tiene un formato valido.");
        if (ValidationUtil.esVacio(passwordPlano) || passwordPlano.length() < 6) {
            errores.add("La contrasena debe tener al menos 6 caracteres.");
        }
        if (!errores.isEmpty()) throw new ValidationException(errores);
    }
}
