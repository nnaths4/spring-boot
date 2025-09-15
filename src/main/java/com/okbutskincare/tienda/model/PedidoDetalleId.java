//esta es la clase de la llave compuesta por id_pedido y id_producto

package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.io.Serializable;
import java.util.Objects;
// para usar Objectsequals y hashCode fácil

@Embeddable
// indica que la clase no es una entidad independiente sino que se trae la informacion de la otra entidad de clave compuesta
public class PedidoDetalleId implements Serializable {

    @Column(name = "id_pedido")
    private Long idPedido;

    @Column(name = "id_producto")
    private Long idProducto;

    // Constructor vacío
    public PedidoDetalleId() {}

    // Constructor con parámetros
    public PedidoDetalleId(Long idPedido, Long idProducto) {
        this.idPedido = idPedido;
        this.idProducto = idProducto;
    }

    // Getters y Setters: leer y modificar
    public Long getIdPedido() { return idPedido; }
    public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }
    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

    // equals y hashCode (importante para la clave compuesta)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PedidoDetalleId)) return false;
        PedidoDetalleId that = (PedidoDetalleId) o;
        return Objects.equals(idPedido, that.idPedido) &&
               Objects.equals(idProducto, that.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPedido, idProducto);
    }
}
