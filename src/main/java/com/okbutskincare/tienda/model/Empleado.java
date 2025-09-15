package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Empleado")
// le dice el nombre exacto de la tabla en Mysql
public class Empleado {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_empleado")
    // relaciona el atributo con la columna real de la tabla
    private Long idEmpleado;

    @Column(nullable = false, length = 100) // no puede ser null
    private String nombre;

    @Column(nullable = false, length = 50) // no puede ser null
    private String rol;

    @Column(nullable = false, length = 100, unique = true) // no puede ser null
    private String email;

    @Column(nullable = false, length = 255) // no puede ser null
    private String contrasena; // almacenar el hash

    // Constructor vacío
    public Empleado() {}

    // Constructor con parámetros
    public Empleado(String nombre, String rol, String email, String contrasena) {
        this.nombre = nombre;
        this.rol = rol;
        this.email = email;
        this.contrasena = contrasena;
    }

   // Getters y Setters: leer y modificar
    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}