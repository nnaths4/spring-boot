package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.math.BigDecimal;
// para usar precios con decimales

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Compra_Detalle")
// le dice el nombre exacto de la tabla en Mysql
public class CompraDetalle {

    @EmbeddedId
    // indica que el campo id es un objeto completo (o sea el creado en CompraDetalleId) que representa la clave primaria
    private CompraDetalleId id;

    @ManyToOne // relación: muchos elementos de CompraDetalle se relacionan con un id de compra
    @MapsId("idCompra") // enlaza con la PK de Compra
    @JoinColumn(name = "id_compra", nullable = false)
    private Compra compra;

    @ManyToOne // relación: muchos elementos de CompraDetalle se relacionan con un id de producto
    @MapsId("idProducto") // enlaza con la PK de Producto
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @Column(nullable = false) // cantidad no puede ser null
    private Integer cantidad;

    @Column(name = "costo_unitario", nullable = false, precision = 10, scale = 2) // recordar que precision 10 es hasta 10 digitos y scale 2 es 2 decimales despues del punto
    private BigDecimal costoUnitario;

    // Constructor vacío
    public CompraDetalle() {}

    // Constructor con parámetros
    public CompraDetalle(Compra compra, Producto producto, Integer cantidad, BigDecimal costoUnitario) {
        this.compra = compra;
        this.producto = producto;
        this.cantidad = cantidad;
        this.costoUnitario = costoUnitario;
        this.id = new CompraDetalleId(compra.getIdCompra(), producto.getIdProducto());
    }

    // Getters y Setters: leer y modificar
    public CompraDetalleId getId() {
        return id;
    }

    public void setId(CompraDetalleId id) {
        this.id = id;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(BigDecimal costoUnitario) {
        this.costoUnitario = costoUnitario;
    }
}
