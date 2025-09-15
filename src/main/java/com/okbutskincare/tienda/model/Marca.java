package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Marca")
// le dice el nombre exacto de la tabla en Mysql
public class Marca {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_marca")
    // relaciona el atributo con la columna real de la tabla
    private Long idMarca;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    // Constructor vacío
    public Marca() {}

    // Constructor con parámetros: crear objeto nuevo
    public Marca(String nombre) {
        this.nombre = nombre;
    }

    // Getters y Setters: leer y modificar
    public Long getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(Long idMarca) {
        this.idMarca = idMarca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
