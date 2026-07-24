package com.miproyecto.demo.application.descuento;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalcularDescuentoService {

    private final List<DescuentoStrategy> estrategias;

    public CalcularDescuentoService(List<DescuentoStrategy> estrategias) {
        this.estrategias = estrategias;
    }

    public double calcular(String tipoCliente, double monto) {
        return estrategias.stream()
                .filter(estrategia -> estrategia.aplica(tipoCliente))
                .findFirst()
                .map(estrategia -> estrategia.calcular(monto))
                .orElse(0.0);
    }
}