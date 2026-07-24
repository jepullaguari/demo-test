package com.miproyecto.demo.infrastructure.adapter.in.web.response;

public class PedidoResponse {

    private Long id;
    private String descripcion;
    private Long usuarioId;

    public PedidoResponse(Long id, String descripcion, Long usuarioId){
        this.id = id;
        this.descripcion = descripcion;
        this.usuarioId = usuarioId;
    }

    public Long getId(){
        return id;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public Long getUsuarioId(){
        return usuarioId;
    }
}
