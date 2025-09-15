package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Metodo_Pago")
// le dice el nombre exacto de la tabla en Mysql
public class MetodoPago {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_metodo_pago")
    // relaciona el atributo con la columna real de la tabla
    private Long idMetodoPago;

    @Column(nullable = false, unique = true, length = 100) // no puede ser null, es unique
    private String nombre;

    // Constructor vacío (requerido)
    public MetodoPago() {}

    // Getters y Setters: leer y modificar
    public Long getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(Long idMetodoPago) { this.idMetodoPago = idMetodoPago; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
