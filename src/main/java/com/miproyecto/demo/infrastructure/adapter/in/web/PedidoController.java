package com.miproyecto.demo.infrastructure.adapter.in.web;

import com.miproyecto.demo.application.pedido.CrearPedidoCommand;
import com.miproyecto.demo.application.pedido.PedidoResult;
import com.miproyecto.demo.infrastructure.adapter.in.web.request.PedidoRequest;
import com.miproyecto.demo.infrastructure.adapter.in.web.response.PedidoResponse;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.miproyecto.demo.domain.port.in.pedido.CrearPedidoUseCase;
import com.miproyecto.demo.domain.port.in.pedido.ListarPedidosPorUsuarioUseCase;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final CrearPedidoUseCase crearPedidoUseCase;
    private final ListarPedidosPorUsuarioUseCase listarPedidosPorUsuarioUseCase;


    public PedidoController(
            CrearPedidoUseCase crearPedidoUseCase,
            ListarPedidosPorUsuarioUseCase listarPedidosPorUsuarioUseCase
    ) {
        this.crearPedidoUseCase = crearPedidoUseCase;
        this.listarPedidosPorUsuarioUseCase = listarPedidosPorUsuarioUseCase;
    }

    @PostMapping
    public PedidoResponse crear(@Valid @RequestBody PedidoRequest request) {

        CrearPedidoCommand command = new CrearPedidoCommand(
                request.getDescripcion(),
                request.getUsuarioId()
        );

        PedidoResult result = crearPedidoUseCase.crear(command);

        return toPedidoResponse(result);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<PedidoResponse> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return listarPedidosPorUsuarioUseCase.listarPorUsuario(usuarioId)
                .stream()
                .map(this::toPedidoResponse)
                .toList();
    }

    private PedidoResponse toPedidoResponse(PedidoResult result) {
        return new PedidoResponse(
                result.getId(),
                result.getDescripcion(),
                result.getUsuarioId()
        );
    }
}
