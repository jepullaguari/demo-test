package com.miproyecto.demo.application.auth;

public class RegistrarUsuarioResult {

    private final String mensaje;

    public RegistrarUsuarioResult(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }
}