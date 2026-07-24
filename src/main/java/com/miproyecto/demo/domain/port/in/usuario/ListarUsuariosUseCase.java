package com.miproyecto.demo.domain.port.in.usuario;

import com.miproyecto.demo.application.usuario.UsuarioResult;

import java.util.List;

public interface ListarUsuariosUseCase {

    List<UsuarioResult> listar();
}
