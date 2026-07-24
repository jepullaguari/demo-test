package com.miproyecto.demo.infrastructure.adapter.in.web.reactive;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioReactiveResponse {

    private Long id;
    private String nombre;
    private String correo;
}
