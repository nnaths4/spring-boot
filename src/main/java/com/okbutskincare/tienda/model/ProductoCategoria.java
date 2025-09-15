package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Producto_Categoria")
// le dice el nombre exacto de la tabla en Mysql
public class ProductoCategoria {

    @EmbeddedId
    // indica que el campo id es un objeto completo (o sea el creado en ProductoCategoriaId) que representa la clave primaria
    private ProductoCategoriaId id;

    @ManyToOne // relacion: muchos elementos de ProductoCategoria pertenecen a un producto
    @MapsId("idProducto")
    // le dice al programa que el valor de id_producto viene del producto ya relacionado en ProductoCategoriaId
    @JoinColumn(name = "id_producto")
    private Producto producto;

    @ManyToOne // relacion: muchos elementos de ProductoCategoria pertenecen a una categoria
    @MapsId("idCategoria")
    // le dice al programa que el valor de id_categoria viene de la categoria ya relacionada en ProductoCategoriaId
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

    // Constructor vacío
    public ProductoCategoria() {}

    // Constructor con parámetros: crear nuevo objeto
    public ProductoCategoria(Producto producto, Categoria categoria) {
        this.producto = producto;
        this.categoria = categoria;
        this.id = new ProductoCategoriaId(producto.getIdProducto(), categoria.getIdCategoria());
    }

    // Getters y Setters: leer y modificar
    public ProductoCategoriaId getId() {
        return id;
    }

    public void setId(ProductoCategoriaId id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
