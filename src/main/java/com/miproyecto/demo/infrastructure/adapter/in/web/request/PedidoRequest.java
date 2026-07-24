package com.miproyecto.demo.infrastructure.adapter.in.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PedidoRequest {

    @NotBlank
    private String descripcion;

    @NotNull
    private Long usuarioId;

    public PedidoRequest(){
    }

    public String getDescripcion(){
        return descripcion;
    }

    public Long getUsuarioId(){
        return usuarioId;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setUsuarioId(Long usuarioId ){
        this.usuarioId = usuarioId;
    }
}
