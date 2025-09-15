package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Pedido_Detalle")
// le dice el nombre exacto de la tabla en Mysql
public class PedidoDetalle {

    @EmbeddedId
    // indica que el campo id es un objeto completo (o sea el creado en PedidoDetalleId) que representa la clave primaria
    private PedidoDetalleId id;

    @ManyToOne // relación: muchos elementos de PedidoDetalle pertenecen a un pedido
    @MapsId("idPedido")
    // le dice al programa que el valor de id_pedido viene del pedido ya relacionado en PedidoDetalleId
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    @ManyToOne // relación: muchos elementos de PedidoDetalle pertenecen a un producto
    @MapsId("idProducto")
    // le dice al programa que el valor de id_producto viene del producto ya relacionado en PedidoDetalleId
    @JoinColumn(name = "id_producto")
    private Producto producto;

    @Column(nullable = false) // cantidad del producto no puede ser null
    private Integer cantidad;

    // Constructor vacío
    public PedidoDetalle() {}

    // Constructor con parámetros
    public PedidoDetalle(Pedido pedido, Producto producto, Integer cantidad) {
        this.pedido = pedido;
        this.producto = producto;
        this.cantidad = cantidad;
        this.id = new PedidoDetalleId(pedido.getIdPedido(), producto.getIdProducto());
    }

    // Getters y Setters: leer y modificar
    public PedidoDetalleId getId() { return id; }
    public void setId(PedidoDetalleId id) { this.id = id; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
