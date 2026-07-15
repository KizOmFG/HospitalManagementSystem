package com.hospital.service;

import com.hospital.exception.AuthenticationException;
import com.hospital.interfaces.AuditoriaService;
import com.hospital.interfaces.UsuarioRepository;
import com.hospital.model.RolTipo;
import com.hospital.model.Usuario;
import com.hospital.util.PasswordUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private AuditoriaService auditoriaService;

    private UsuarioServiceImpl usuarioService;

    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioServiceImpl(usuarioRepository, auditoriaService);
    }

    private Usuario usuarioActivo(String password) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1);
        usuario.setUsername("jperez");
        usuario.setPasswordHash(PasswordUtil.hash(password));
        usuario.setRol(RolTipo.RECEPCIONISTA);
        usuario.setActivo(true);
        return usuario;
    }

    @Test
    void login_credencialesValidas_retornaUsuarioYRegistraAuditoria() {
        when(usuarioRepository.findByUsername("jperez")).thenReturn(Optional.of(usuarioActivo("Clave123")));

        Usuario resultado = usuarioService.login("jperez", "Clave123");

        assertEquals("jperez", resultado.getUsername());
        verify(auditoriaService).registrar(eq(1), eq("LOGIN"), eq("Usuario"), eq(1), anyString());
    }

    @Test
    void login_passwordIncorrecta_lanzaAuthenticationException() {
        when(usuarioRepository.findByUsername("jperez")).thenReturn(Optional.of(usuarioActivo("Clave123")));

        assertThrows(AuthenticationException.class, () -> usuarioService.login("jperez", "otraClave"));
        verifyNoInteractions(auditoriaService);
    }

    @Test
    void login_usuarioInexistente_lanzaAuthenticationException() {
        when(usuarioRepository.findByUsername("desconocido")).thenReturn(Optional.empty());

        assertThrows(AuthenticationException.class, () -> usuarioService.login("desconocido", "Clave123"));
    }

    @Test
    void login_usuarioInactivo_lanzaAuthenticationException() {
        Usuario inactivo = usuarioActivo("Clave123");
        inactivo.setActivo(false);
        when(usuarioRepository.findByUsername("jperez")).thenReturn(Optional.of(inactivo));

        assertThrows(AuthenticationException.class, () -> usuarioService.login("jperez", "Clave123"));
    }
}
