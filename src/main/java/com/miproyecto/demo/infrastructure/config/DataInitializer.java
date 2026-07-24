package com.miproyecto.demo.infrastructure.config;

import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.UsuarioJpaEntity;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.repository.UsuarioJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            UsuarioJpaRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (!usuarioRepository.existsByUsername("admin")) {
                UsuarioJpaEntity usuario = new UsuarioJpaEntity();
                usuario.setNombre("Administrador");
                usuario.setCorreo("admin@mail.com");
                usuario.setUsername("admin");
                usuario.setPassword(passwordEncoder.encode("123456"));
                usuario.setRol("ROLE_ADMIN");

                usuarioRepository.save(usuario);
            }
        };
    }
}
