//esta es la clase de la llave compuesta por id_carrito y id_producto

package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.io.Serializable;
import java.util.Objects;
// para usar Objectsequals y hashCode fácil

@Embeddable
// indica que la clase no es una entidad independiente sino que se trae la informacion de la otra entidad de clave compuesta
public class CarritoDetalleId implements Serializable {

    @Column(name = "id_carrito")
    private Long idCarrito;

    @Column(name = "id_producto")
    private Long idProducto;

    // Constructor vacío
    public CarritoDetalleId() {}

    // Constructor con parámetros: crear nueva relación entre ids
    public CarritoDetalleId(Long idCarrito, Long idProducto) {
        this.idCarrito = idCarrito;
        this.idProducto = idProducto;
    }

    // Getters y Setters: leer y modificar
    public Long getIdCarrito() { return idCarrito; }
    public void setIdCarrito(Long idCarrito) { this.idCarrito = idCarrito; }
    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

    // equals y hashCode (importante para la clave compuesta)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CarritoDetalleId)) return false;
        CarritoDetalleId that = (CarritoDetalleId) o;
        return Objects.equals(idCarrito, that.idCarrito) &&
               Objects.equals(idProducto, that.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCarrito, idProducto);
    }
}
