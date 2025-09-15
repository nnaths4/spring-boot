package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.time.LocalDateTime;
// para poder usar records historicos (asumiendo que el cliente pueda tener varios carritos a lo largo del tiempo)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Carrito")
// le dice el nombre exacto de la tabla en Mysql
public class Carrito {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_carrito")
    // relaciona el atributo con la columna real de la tabla
    private Long idCarrito;

    @ManyToOne // relacion: muchos carritos pueden pertenecer a un cliente
    @JoinColumn(name = "id_cliente", nullable = false) // join con id_cliente, no puede ser null
    private Cliente cliente;

    @Column(name = "fecha_creacion", nullable = false, updatable = false, // no puede ser null
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP") // para hacer timestamp del momento
    private LocalDateTime fechaCreacion;

    // Constructor vacío (requerido)
    public Carrito() {}

    // Getters y Setters: leer y modificar
    public Long getIdCarrito() {
        return idCarrito;
    }
    public void setIdCarrito(Long idCarrito) {
        this.idCarrito = idCarrito;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
