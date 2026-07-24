package com.miproyecto.demo.infrastructure.adapter.out.persistence.repository;

import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.UsuarioJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity, Long> {

    boolean existsByCorreo(String correo);


    Optional<UsuarioJpaEntity> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<UsuarioJpaEntity> findByCorreo(String correo);
}
