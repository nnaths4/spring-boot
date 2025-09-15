package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Carrito_Detalle")
// le dice el nombre exacto de la tabla en Mysql
public class CarritoDetalle {

    @EmbeddedId
    // indica que el campo id es un objeto completo (o sea el creado en ProductoCategoriaId) que representa la clave primaria
    private CarritoDetalleId id;

    @ManyToOne // relación: muchos elementos de CarritoDetalle pertenecen a un carrito
    @MapsId("idCarrito")
    // le dice al programa que el valor de id_carrito viene del carrito ya relacionado en CarritoDetalleId
    @JoinColumn(name = "id_carrito")
    private Carrito carrito;

    @ManyToOne // relación: muchos elementos de CarritoDetalle pertenecen a un producto
    @MapsId("idProducto")
    // le dice al programa que el valor de id_carrito viene del producto ya relacionado en CarritoDetalleId
    @JoinColumn(name = "id_producto")
    private Producto producto;

    @Column(nullable = false) // no puede ser null
    private Integer cantidad;

    // Constructor vacío (requerido)
    public CarritoDetalle() {}

    // Constructor con parámetros: para crear nuevo objeto
    public CarritoDetalle(Carrito carrito, Producto producto, Integer cantidad) {
        this.carrito = carrito;
        this.producto = producto;
        this.cantidad = cantidad;
        this.id = new CarritoDetalleId(carrito.getIdCarrito(), producto.getIdProducto());
    }

    // Getters y Setters: leer y modificar
    public CarritoDetalleId getId() { return id; }
    public void setId(CarritoDetalleId id) { this.id = id; }
    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
