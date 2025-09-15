package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.math.BigDecimal;
// para usar BigDecimal para precios
import java.time.LocalDate;
// para usar fechas

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Compra")
// le dice el nombre exacto de la tabla en Mysql
public class Compra {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_compra")
    // relaciona el atributo con la columna real de la tabla
    private Long idCompra;

    @ManyToOne // relación: muchas compras de la empresa pueden ser con un proveedor
    @JoinColumn(name = "id_proveedor", nullable = false)
    private Proveedor proveedor;

    @Column(name = "fecha_compra", nullable = false) // no puede ser null
    private LocalDate fechaCompra;

    @Column(name = "costo_total", nullable = false, precision = 10, scale = 2) // recordar que precision 10 es hasta 10 digitos y scale 2 es 2 decimales despues del punto
    private BigDecimal costoTotal;

    // Constructor vacío
    public Compra() {}

    // Constructor con parámetros
    public Compra(Proveedor proveedor, LocalDate fechaCompra, BigDecimal costoTotal) {
        this.proveedor = proveedor;
        this.fechaCompra = fechaCompra;
        this.costoTotal = costoTotal;
    }

    // Getters y Setters: leer y modificar
    public Long getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(Long idCompra) {
        this.idCompra = idCompra;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }
}
