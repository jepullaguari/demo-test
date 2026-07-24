package com.miproyecto.demo.domain.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class Usuario {

    private Long id;
    private String nombre;
    private String correo;
    private String username;
    private String password;
    private String rol;

}
