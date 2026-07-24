package com.miproyecto.demo.application.usuario;


import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.in.usuario.ObtenerUsuarioUseCase;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ObtenerUsuarioService implements ObtenerUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public ObtenerUsuarioService(UsuarioRepositoryPort usuarioRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public UsuarioResult obtenerPorId(Long id) {
        Usuario usuario = usuarioRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));

        return new UsuarioResult(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo()
        );
    }

}
