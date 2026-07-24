package com.miproyecto.demo.domain.port.in.pedido;

import com.miproyecto.demo.application.pedido.CrearPedidoCommand;
import com.miproyecto.demo.application.pedido.PedidoResult;

public interface CrearPedidoUseCase {

    PedidoResult crear(CrearPedidoCommand command);
}