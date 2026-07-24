package com.miproyecto.demo.application.usuario;

public class ActualizarUsuarioCommand {

    private final Long id;
    private final String nombre;
    private final String correo;

    public ActualizarUsuarioCommand(Long id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}