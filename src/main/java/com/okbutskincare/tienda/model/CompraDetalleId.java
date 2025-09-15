// esta es la clase para la clave compuesta de CompraDetalle

package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.io.Serializable;
import java.util.Objects;
// para usar Objectsequals y hashCode fácil

@Embeddable
// indica que la clase no es una entidad independiente sino que se trae la informacion de la otra entidad de clave compuesta
public class CompraDetalleId implements Serializable {

    private Long idCompra;
    private Long idProducto;

    // Constructor vacío
    public CompraDetalleId() {}

    // Constructor con parámetros: nueva relación
    public CompraDetalleId(Long idCompra, Long idProducto) {
        this.idCompra = idCompra;
        this.idProducto = idProducto;
    }

    // Getters y Setters: leer y modificar
    public Long getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(Long idCompra) {
        this.idCompra = idCompra;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    // equals y hashCode (importante en claves compuestas)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CompraDetalleId)) return false;
        CompraDetalleId that = (CompraDetalleId) o;
        return Objects.equals(idCompra, that.idCompra) &&
               Objects.equals(idProducto, that.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCompra, idProducto);
    }
}
