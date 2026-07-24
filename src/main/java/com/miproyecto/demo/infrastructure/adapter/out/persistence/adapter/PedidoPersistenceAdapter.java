package com.miproyecto.demo.infrastructure.adapter.out.persistence.adapter;

import com.miproyecto.demo.domain.model.Pedido;
import com.miproyecto.demo.domain.port.out.PedidoRepositoryPort;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.PedidoJpaEntity;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.UsuarioJpaEntity;
import com.miproyecto.demo.infrastructure.adapter.out.persistence.repository.PedidoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoPersistenceAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository pedidoJpaRepository;

    public PedidoPersistenceAdapter(PedidoJpaRepository pedidoJpaRepository) {
        this.pedidoJpaRepository = pedidoJpaRepository;
    }

    @Override
    public Pedido guardar(Pedido pedido) {

        UsuarioJpaEntity usuarioEntity = new UsuarioJpaEntity();
        usuarioEntity.setId(pedido.getUsuarioId());

        PedidoJpaEntity entity = new PedidoJpaEntity();
        entity.setDescripcion(pedido.getDescripcion());
        entity.setUsuario(usuarioEntity);

        PedidoJpaEntity guardado = pedidoJpaRepository.save(entity);

        return new Pedido(
                guardado.getId(),
                guardado.getDescripcion(),
                guardado.getUsuario().getId()
        );
    }

    @Override
    public List<Pedido> listarPorUsuario(Long usuarioId) {
        return pedidoJpaRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(entity -> new Pedido(
                        entity.getId(),
                        entity.getDescripcion(),
                        entity.getUsuario().getId()
                ))
                .toList();
    }
}