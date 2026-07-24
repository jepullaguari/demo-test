package com.miproyecto.demo.application.usuario;


import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.in.usuario.ListarUsuariosUseCase;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarUsuariosService implements ListarUsuariosUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;

    @Override
    public List<UsuarioResult> listar() {
        return usuarioRepositoryPort.listar()
                .stream()
                .map(this::toResult)
                .toList();
    }

    private UsuarioResult toResult(Usuario usuario) {
        return new UsuarioResult(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo()
        );
    }
}