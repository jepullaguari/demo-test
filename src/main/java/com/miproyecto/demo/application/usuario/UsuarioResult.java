package com.miproyecto.demo.application.usuario;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioResult {

    private final Long id;
    private final String nombre;
    private final String correo;

}
