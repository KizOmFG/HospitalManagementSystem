package com.hospital.controller;

import com.hospital.interfaces.UsuarioService;
import com.hospital.model.Usuario;

public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    public Usuario login(String username, String password) {
        return usuarioService.login(username, password);
    }
}
