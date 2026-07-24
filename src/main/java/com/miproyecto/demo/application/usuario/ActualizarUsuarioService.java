package com.miproyecto.demo.application.usuario;


import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.in.usuario.ActualizarUsuarioUseCase;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.BadRequestException;
import com.miproyecto.demo.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ActualizarUsuarioService implements ActualizarUsuarioUseCase {
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public ActualizarUsuarioService(UsuarioRepositoryPort usuarioRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public UsuarioResult actualizar(ActualizarUsuarioCommand command) {

        Usuario actual = usuarioRepositoryPort.buscarPorId(command.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + command.getId()));

        Usuario existentePorCorreo = usuarioRepositoryPort.buscarPorCorreo(command.getCorreo());

        if (existentePorCorreo != null && !existentePorCorreo.getId().equals(command.getId())) {
            throw new BadRequestException("El correo ya está registrado en otro usuario");
        }

        Usuario actualizado = Usuario.builder()
                .id(actual.getId())
                .nombre(command.getNombre())
                .correo(command.getCorreo())
                .username(actual.getUsername())
                .password(actual.getPassword())
                .rol(actual.getRol())
                .build();

        Usuario guardado = usuarioRepositoryPort.guardar(actualizado);

        return new UsuarioResult(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getCorreo()
        );
    }
}
