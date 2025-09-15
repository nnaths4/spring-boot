package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.math.BigDecimal;
// para usar precios con decimales
import java.time.LocalDate;
// para usar fechas

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Gasto")
// le dice el nombre exacto de la tabla en Mysql
public class Gasto {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_gasto")
    // relaciona el atributo con la columna real de la tabla
    private Long idGasto;

    @Column(nullable = false, length = 200) // debe dejar registrado el detalle del gasto
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2) // recordar que precision 10 es hasta 10 digitos y scale 2 es 2 decimales despues del punto
    private BigDecimal monto;

    @Column(nullable = false) // no puede ser null
    private LocalDate fecha;

    @Column(nullable = false, length = 50) // no puede ser null
    private String categoria;

    // Constructor vacío
    public Gasto() {}

    // Constructor con parámetros
    public Gasto(String descripcion, BigDecimal monto, LocalDate fecha, String categoria) {
        this.descripcion = descripcion;
        this.monto = monto;
        this.fecha = fecha;
        this.categoria = categoria;
    }

    // Getters y Setters: leer y modificar
    public Long getIdGasto() {
        return idGasto;
    }

    public void setIdGasto(Long idGasto) {
        this.idGasto = idGasto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
