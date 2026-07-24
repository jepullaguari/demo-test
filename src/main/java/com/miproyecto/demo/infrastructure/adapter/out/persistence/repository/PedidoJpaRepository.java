package com.miproyecto.demo.infrastructure.adapter.out.persistence.repository;

import com.miproyecto.demo.infrastructure.adapter.out.persistence.entity.PedidoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoJpaRepository extends JpaRepository<PedidoJpaEntity, Long> {

    List<PedidoJpaEntity> findByUsuarioId(Long usuarioId);
}
