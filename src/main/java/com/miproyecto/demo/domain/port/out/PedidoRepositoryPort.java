package com.miproyecto.demo.domain.port.out;

import com.miproyecto.demo.domain.model.Pedido;

import java.util.List;

public interface PedidoRepositoryPort {

    Pedido guardar(Pedido pedido);

    List<Pedido> listarPorUsuario(Long usuarioId);
}