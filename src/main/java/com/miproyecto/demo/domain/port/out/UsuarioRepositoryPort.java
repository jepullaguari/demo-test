package com.miproyecto.demo.domain.port.out;

import com.miproyecto.demo.domain.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepositoryPort {

    boolean existePorUsername(String username);

    boolean existePorCorreo(String correo);

    Usuario guardar(Usuario usuario);

    //
    List<Usuario> listar();

    Optional<Usuario> buscarPorId(Long id);

    void eliminar(Usuario usuario);

    Usuario buscarPorCorreo(String correo);
}