//esta es SOLAMENTE la clase de la clave compuesta, en mysql esta tabla esta relacionando directamente el id del producto y el id de la categoria

package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.io.Serializable;
import java.util.Objects;
// para usar Objectsequals y hashCode fácil

@Embeddable
// indica que la clase no es una entidad independiente sino que se trae la informacion de la otra entidad de clave compuesta
public class ProductoCategoriaId implements Serializable {

    @Column(name = "id_producto")
    private Long idProducto;

    @Column(name = "id_categoria")
    private Long idCategoria;

    // Constructor vacío
    public ProductoCategoriaId() {}

    // Constructor con parámetros: crear nueva relación entre ids
    public ProductoCategoriaId(Long idProducto, Long idCategoria) {
        this.idProducto = idProducto;
        this.idCategoria = idCategoria;
    }

    // Getters y Setters: leer y modificar
    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    // equals y hashCode (importante para la clave compuesta)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductoCategoriaId)) return false;
        ProductoCategoriaId that = (ProductoCategoriaId) o;
        return Objects.equals(idProducto, that.idProducto) &&
               Objects.equals(idCategoria, that.idCategoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProducto, idCategoria);
    }
}
