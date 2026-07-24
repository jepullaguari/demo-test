package com.miproyecto.demo.domain.port.in.usuario;

import com.miproyecto.demo.application.usuario.CrearUsuarioCommand;
import com.miproyecto.demo.application.usuario.UsuarioResult;

public interface CrearUsuarioUseCase {

    UsuarioResult crear(CrearUsuarioCommand command);
}
