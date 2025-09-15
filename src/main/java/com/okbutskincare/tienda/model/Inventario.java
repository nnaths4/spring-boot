package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Inventario")
// le dice el nombre exacto de la tabla en Mysql
public class Inventario {

    @Id
    // esta columna es la clave primaria
    @Column(name = "id_producto")
    // relaciona el atributo con la columna real de la tabla
    private Long idProducto;

    @OneToOne // relación
    @MapsId
    @JoinColumn(name = "id_producto")
    private Producto producto;

    @Column(name = "stock_actual", nullable = false) // no puede estar null
    private Integer stockActual;

    @Column(name = "stock_minimo", nullable = false) // no puede estar null
    private Integer stockMinimo = 0;

    // Constructor vacío
    public Inventario() {}

    // Constructor con parámetros: para crear nuevo objeto
    public Inventario(Producto producto, Integer stockActual, Integer stockMinimo) {
        this.producto = producto;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    // Getters y Setters: leer y modificar
    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
}
