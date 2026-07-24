package com.miproyecto.demo.infrastructure.mapper;

import com.miproyecto.demo.application.usuario.UsuarioResult;
import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.UsuarioResponse;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.UsuarioJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toDomain(UsuarioJpaEntity entity) {
        return Usuario.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .correo(entity.getCorreo())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .rol(entity.getRol())
                .build();

    }

    public UsuarioJpaEntity toEntity(Usuario usuario) {
        UsuarioJpaEntity entity = new UsuarioJpaEntity();

        entity.setId(usuario.getId());
        entity.setNombre(usuario.getNombre());
        entity.setCorreo(usuario.getCorreo());
        entity.setUsername(usuario.getUsername());
        entity.setPassword(usuario.getPassword());
        entity.setRol(usuario.getRol());

        return entity;
    }

    public UsuarioResponse toResponse(UsuarioResult result) {
        return new UsuarioResponse(
                result.getId(),
                result.getNombre(),
                result.getCorreo()
        );
    }
}
