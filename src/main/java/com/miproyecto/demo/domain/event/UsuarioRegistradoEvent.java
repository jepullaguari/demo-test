package com.miproyecto.demo.domain.event;

public class UsuarioRegistradoEvent {

    private final Long usuarioId;
    private final String username;
    private final String correo;

    public UsuarioRegistradoEvent(Long usuarioId, String username, String correo) {
        this.usuarioId = usuarioId;
        this.username = username;
        this.correo = correo;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getUsername() {
        return username;
    }

    public String getCorreo() {
        return correo;
    }
}