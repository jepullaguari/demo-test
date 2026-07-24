package com.miproyecto.demo.domain.port.in.usuario;

import com.miproyecto.demo.application.usuario.UsuarioResult;

public interface ObtenerUsuarioUseCase {

    UsuarioResult obtenerPorId(Long id);
}