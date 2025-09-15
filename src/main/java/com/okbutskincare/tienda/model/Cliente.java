package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Cliente")
// le dice el nombre exacto de la tabla en Mysql
public class Cliente {

    @Id
    // esta columna es la clave primaria
    @Column(name = "id_cliente", length = 20)
    // relaciona el atributo con la columna real de la tabla
    private String idCliente; // en este caso no se coloca la parte de auto incrementable porque la cédula es la PK

    @Column(nullable = false, length = 100) // no puede ser null
    private String nombres;

    @Column(name = "primer_apellido", nullable = false, length = 100) // no puede ser null
    private String primerApellido;

    @Column(name = "segundo_apellido", length = 100) // no puede ser null
    private String segundoApellido;

    @Column(nullable = false, length = 200) // no puede ser null
    private String direccion;

    @Column(nullable = false, length = 100) // no puede ser null
    private String ciudad;

    @Column(nullable = false, length = 100) // no puede ser null
    private String departamento;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100, unique = true) // debe ser unico
    private String email;

    // Constructor vacío (requerido)
    public Cliente() {}

    // Getters y Setters: leer y modificar
    public String getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    public String getNombres() {
        return nombres;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    public String getPrimerApellido() {
        return primerApellido;
    }
    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }
    public String getSegundoApellido() {
        return segundoApellido;
    }
    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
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
