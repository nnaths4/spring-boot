package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Proveedor")
// le dice el nombre exacto de la tabla en Mysql
public class Proveedor {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_proveedor")
    // relaciona el atributo con la columna real de la tabla
    private Long idProveedor;

    @Column(nullable = false, length = 100) // no puede ser null
    private String nombre;

    @Column(length = 100)
    private String web;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String email;

    // Constructor vacío (obligatorio para JPA)
    public Proveedor() {}

    // Constructor con parámetros útiles
    public Proveedor(String nombre, String web, String telefono, String email) {
        this.nombre = nombre;
        this.web = web;
        this.telefono = telefono;
        this.email = email;
    }

    // Getters y Setters: leer y modificar
    public Long getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Long idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
