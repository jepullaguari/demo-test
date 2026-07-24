package com.miproyecto.demo.application.pedido;

import com.miproyecto.demo.domain.model.Pedido;
import com.miproyecto.demo.domain.port.in.pedido.ListarPedidosPorUsuarioUseCase;
import com.miproyecto.demo.domain.port.out.PedidoRepositoryPort;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarPedidosPorUsuarioService implements ListarPedidosPorUsuarioUseCase {

    private final PedidoRepositoryPort pedidoRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public ListarPedidosPorUsuarioService(
            PedidoRepositoryPort pedidoRepositoryPort,
            UsuarioRepositoryPort usuarioRepositoryPort
    ) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public List<PedidoResult> listarPorUsuario(Long usuarioId) {

        usuarioRepositoryPort.buscarPorId(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + usuarioId
                ));

        return pedidoRepositoryPort.listarPorUsuario(usuarioId)
                .stream()
                .map(this::toResult)
                .toList();
    }

    private PedidoResult toResult(Pedido pedido) {
        return new PedidoResult(
                pedido.getId(),
                pedido.getDescripcion(),
                pedido.getUsuarioId()
        );
    }
}
