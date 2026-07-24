package com.miproyecto.demo.application.auth;

public class RegistrarUsuarioCommand {

    private final String nombre;
    private final String correo;
    private final String username;
    private final String password;

    public RegistrarUsuarioCommand(String nombre, String correo, String username, String password) {
        this.nombre = nombre;
        this.correo = correo;
        this.username = username;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
