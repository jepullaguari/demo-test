package com.miproyecto.demo.application.auth;

import com.miproyecto.demo.domain.factory.UsuarioFactory;
import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.in.auth.RegistrarUsuarioUseCase;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.BadRequestException;
import com.miproyecto.demo.domain.specification.UsuarioRegistroValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.miproyecto.demo.domain.event.UsuarioRegistradoEvent;
import org.springframework.context.ApplicationEventPublisher;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegistrarUsuarioService implements RegistrarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioFactory usuarioFactory;
    private final ApplicationEventPublisher eventPublisher;


    @Override
    public RegistrarUsuarioResult registrar(RegistrarUsuarioCommand request) {

        log.info("Iniciando registro de usuario {}", request.getUsername());


        if (usuarioRepositoryPort.existePorUsername(request.getUsername())) {
            log.warn("Intento de registro con username duplicado: {}", request.getUsername());
            throw new BadRequestException("El username ya está registrado");
        }

        if (usuarioRepositoryPort.existePorCorreo(request.getCorreo())) {
            log.warn("Intento de registro con correo duplicado: {}", request.getCorreo());
            throw new BadRequestException("El correo ya está registrado");
        }

        String passwordHash = passwordEncoder.encode(request.getPassword());

        Usuario usuario = usuarioFactory.crearUsuarioNormal(
                request.getNombre(),
                request.getCorreo(),
                request.getUsername(),
                passwordHash
        );

        UsuarioRegistroValidator validator = new UsuarioRegistroValidator();
        validator.validar(usuario);

        Usuario guardado = usuarioRepositoryPort.guardar(usuario);

        log.info("Usuario registrado correctamente. id={}, username={}",
                guardado.getId(),
                guardado.getUsername()
        );

        eventPublisher.publishEvent(
                new UsuarioRegistradoEvent(
                        guardado.getId(),
                        guardado.getUsername(),
                        guardado.getCorreo()
                )
        );

        log.debug("Evento UsuarioRegistradoEvent publicado para username={}", guardado.getUsername());

        return new RegistrarUsuarioResult("Usuario registrado correctamente");
    }

}
