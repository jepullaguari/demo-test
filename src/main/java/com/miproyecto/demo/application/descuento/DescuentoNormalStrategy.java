package com.miproyecto.demo.application.descuento;

import org.springframework.stereotype.Component;


@Component
public class DescuentoNormalStrategy implements DescuentoStrategy {

    @Override
    public boolean aplica(String tipoCliente) {
        return "NORMAL".equals(tipoCliente);
    }

    @Override
    public double calcular(double monto) {
        return monto * 0.05;
    }
}