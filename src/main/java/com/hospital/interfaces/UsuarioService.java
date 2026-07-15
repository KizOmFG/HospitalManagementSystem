package com.hospital.interfaces;

import com.hospital.model.RolTipo;
import com.hospital.model.Usuario;

public interface UsuarioService extends CrudService<Usuario, Integer> {
    Usuario login(String username, String password);

    Usuario registrar(RolTipo rolTipo, Usuario datos, String passwordPlano);
}
