package com.miproyecto.demo.domain.port.in.pedido;

import com.miproyecto.demo.application.pedido.PedidoResult;

import java.util.List;

public interface ListarPedidosPorUsuarioUseCase {

    List<PedidoResult> listarPorUsuario(Long usuarioId);
}