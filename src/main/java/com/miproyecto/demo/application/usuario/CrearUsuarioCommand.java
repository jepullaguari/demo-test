package com.miproyecto.demo.application.usuario;

public class CrearUsuarioCommand {

    private final String nombre;
    private final String correo;

    public CrearUsuarioCommand(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}
