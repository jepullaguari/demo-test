package com.miproyecto.demo.application.descuento;

public interface DescuentoStrategy {

    boolean aplica(String tipoCliente);

    double calcular(double monto);
}
