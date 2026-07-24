package com.miproyecto.demo.infrastructure.adapter.out.persistence.adapter;

import com.miproyecto.demo.domain.model.Usuario;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.UsuarioJpaEntity;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.miproyecto.demo.infrastructure.mapper.UsuarioMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;


@Component
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {


    private final UsuarioJpaRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioPersistenceAdapter(UsuarioJpaRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public boolean existePorUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }

    @Override
    public boolean existePorCorreo(String correo) {
        return usuarioRepository.existsByCorreo(correo);
    }

    @Override
    public Usuario guardar(Usuario usuario) {

        UsuarioJpaEntity entity = usuarioMapper.toEntity(usuario);
        UsuarioJpaEntity guardado = usuarioRepository.save(entity);

        return usuarioMapper.toDomain(guardado);
    }

    @Override
    public List<Usuario> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .map(usuarioMapper::toDomain);
    }

    @Override
    public void eliminar(Usuario usuario) {
        UsuarioJpaEntity entity = new UsuarioJpaEntity();
        entity.setId(usuario.getId());

        usuarioRepository.delete(entity);
    }

    @Override
    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .map(entity ->
                        Usuario.builder()
                                .id(entity.getId())
                                .nombre(entity.getNombre())
                                .correo(entity.getCorreo())
                                .username(entity.getUsername())
                                .password(entity.getPassword())
                                .rol(entity.getRol())
                                .build()

                )
                .orElse(null);
    }
}

