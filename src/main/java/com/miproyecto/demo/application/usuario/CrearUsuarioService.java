package com.miproyecto.demo.application.usuario;

import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.in.usuario.CrearUsuarioUseCase;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CrearUsuarioService implements CrearUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PasswordEncoder passwordEncoder;

    public CrearUsuarioService(
            UsuarioRepositoryPort usuarioRepositoryPort,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UsuarioResult crear(CrearUsuarioCommand command) {

        if (usuarioRepositoryPort.existePorCorreo(command.getCorreo())) {
            throw new BadRequestException("El correo ya está registrado");
        }

        String usernameGenerado = command.getCorreo();

        if (usuarioRepositoryPort.existePorUsername(usernameGenerado)) {
            throw new BadRequestException("El username ya está registrado");
        }

        Usuario usuario = Usuario.builder()
                .id(null)
                .nombre(command.getNombre())
                .correo(command.getCorreo())
                .username(usernameGenerado)
                .password(passwordEncoder.encode("123456"))
                .rol("ROLE_USER")
                .build();


        Usuario guardado = usuarioRepositoryPort.guardar(usuario);

        return new UsuarioResult(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getCorreo()
        );
    }
}