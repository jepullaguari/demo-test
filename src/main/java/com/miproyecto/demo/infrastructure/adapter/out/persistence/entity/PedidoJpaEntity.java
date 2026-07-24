package com.miproyecto.demo.infrastructure.adapter.out.persistence.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "pedido")
public class PedidoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id")
    private UsuarioJpaEntity usuario;

    public PedidoJpaEntity() {
    }

    public PedidoJpaEntity(Long id, String descripcion, UsuarioJpaEntity usuario) {
        this.id = id;
        this.descripcion = descripcion;
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public UsuarioJpaEntity getUsuario() {
        return usuario;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setUsuario(UsuarioJpaEntity usuario) {
        this.usuario = usuario;
    }

}
