package com.miproyecto.demo.infrastructure.adapter.in.web.request;

import jakarta.validation.constraints.NotBlank;

public class SaludoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    public SaludoRequest() {
    }

    public SaludoRequest(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
