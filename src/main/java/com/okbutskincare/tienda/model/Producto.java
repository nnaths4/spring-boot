package com.okbutskincare.tienda.model;  
// en qué paquete está ubicada esta clase.

import jakarta.persistence.*;  
// importar las anotaciones de JPA (relacion con BD)

import java.util.Objects;  
// para usar Objectsequals y hashCode fácil

import java.math.BigDecimal; 
// para poder usar BigDecimal en precios

@Entity  
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "producto")  
// le dice el nombre exacto de la tabla en Mysql

public class Producto {

    @Id  
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_producto")  
    // relaciona el atributo con la columna real de la tabla
    private Long idProducto;

    @Column(nullable = false, length = 100)  
    // dice que el campo no puede ser nulo y tendrá un máximo de 100 caracteres
    private String nombre;

    @Column(length = 255)  
    // descripción puede ser nula y hasta 255 caracteres
    private String descripcion;

    @Column(name = "precio_compra", nullable = false, precision = 10, scale = 2)
    // precision son que acepta hasta 10 digitos, scale son 2 decimales despues del punto
    private BigDecimal precioCompra;

    @Column(name = "precio_venta", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioVenta;
    
    @ManyToOne
    @JoinColumn(name = "id_marca", nullable = false)
    private Marca marca;

    // Constructor vacio (requerido)
    public Producto() {}

    // Constructor con parametros (para crear objetos )
    public Producto(String nombre, String descripcion, BigDecimal precioCompra, BigDecimal precioVenta, Marca marca) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.marca = marca;
    }
    // Getters y Setters (para ver y modificar los atributos)
    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public BigDecimal getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(BigDecimal precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    
    // equals y hashCode para comparar objetos 
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;  // recordar!!: si es el mismo objeto en memoria son iguales
        if (o == null || getClass() != o.getClass()) return false;  // si no son de la misma clase no son iguales
        Producto producto = (Producto) o;  
        return Objects.equals(idProducto, producto.idProducto);  // se comparan por ID
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProducto);  // genera un codigo unico basado en ID
    }
}
