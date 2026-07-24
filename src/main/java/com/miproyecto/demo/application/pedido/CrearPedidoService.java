package com.miproyecto.demo.application.pedido;


import com.miproyecto.demo.domain.model.Pedido;
import com.miproyecto.demo.domain.port.in.pedido.CrearPedidoUseCase;
import com.miproyecto.demo.domain.port.out.PedidoRepositoryPort;
import com.miproyecto.demo.domain.port.out.UsuarioRepositoryPort;
import com.miproyecto.demo.domain.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CrearPedidoService implements CrearPedidoUseCase {

    private final PedidoRepositoryPort pedidoRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public CrearPedidoService(
            PedidoRepositoryPort pedidoRepositoryPort,
            UsuarioRepositoryPort usuarioRepositoryPort
    ) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public PedidoResult crear(CrearPedidoCommand command) {

        usuarioRepositoryPort.buscarPorId(command.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + command.getUsuarioId()
                ));

        Pedido pedido = new Pedido(
                null,
                command.getDescripcion(),
                command.getUsuarioId()
        );

        Pedido guardado = pedidoRepositoryPort.guardar(pedido);

        return new PedidoResult(
                guardado.getId(),
                guardado.getDescripcion(),
                guardado.getUsuarioId()
        );
    }
}