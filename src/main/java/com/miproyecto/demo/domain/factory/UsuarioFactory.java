package com.miproyecto.demo.domain.factory;

import com.miproyecto.demo.domain.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioFactory {

    public Usuario crearUsuarioNormal(
            String nombre,
            String correo,
            String username,
            String passwordHash
    ) {
        return Usuario.builder()
                .nombre(nombre)
                .correo(correo)
                .username(username)
                .password(passwordHash)
                .rol("ROLE_USER")
                .build();
    }

    public Usuario crearUsuarioAdmin(
            String nombre,
            String correo,
            String username,
            String passwordHash
    ) {
        return Usuario.builder()
                .nombre(nombre)
                .correo(correo)
                .username(username)
                .password(passwordHash)
                .rol("ROLE_ADMIN")
                .build();
    }
}