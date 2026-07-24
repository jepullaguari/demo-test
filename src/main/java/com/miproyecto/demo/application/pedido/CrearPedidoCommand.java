package com.miproyecto.demo.application.pedido;

public class CrearPedidoCommand {

    private final String descripcion;
    private final Long usuarioId;

    public CrearPedidoCommand(String descripcion, Long usuarioId) {
        this.descripcion = descripcion;
        this.usuarioId = usuarioId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }
}
