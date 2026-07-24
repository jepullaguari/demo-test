package com.miproyecto.demo.application.pedido;

public class PedidoResult {

    private final Long id;
    private final String descripcion;
    private final Long usuarioId;

    public PedidoResult(Long id, String descripcion, Long usuarioId) {
        this.id = id;
        this.descripcion = descripcion;
        this.usuarioId = usuarioId;
    }

    public Long getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }
}
