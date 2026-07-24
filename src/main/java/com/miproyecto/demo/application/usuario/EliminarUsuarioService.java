package com.miproyecto.demo.application.usuario;

import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.in.usuario.EliminarUsuarioUseCase;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class EliminarUsuarioService implements EliminarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public EliminarUsuarioService(UsuarioRepositoryPort usuarioRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public void eliminar(Long id) {
        Usuario usuario = usuarioRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));

        usuarioRepositoryPort.eliminar(usuario);
    }

}
