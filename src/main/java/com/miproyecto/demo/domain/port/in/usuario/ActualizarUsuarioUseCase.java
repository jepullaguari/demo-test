package com.miproyecto.demo.domain.port.in.usuario;

import com.miproyecto.demo.application.usuario.ActualizarUsuarioCommand;
import com.miproyecto.demo.application.usuario.UsuarioResult;

public interface ActualizarUsuarioUseCase {

    UsuarioResult actualizar(ActualizarUsuarioCommand command);
}