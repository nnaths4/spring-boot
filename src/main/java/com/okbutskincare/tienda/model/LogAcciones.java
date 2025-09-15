package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.time.LocalDateTime;
// para usar fechas

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Log_Acciones")
// le dice el nombre exacto de la tabla en Mysql
public class LogAcciones {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_log")
   // relaciona el atributo con la columna real de la tabla
    private Long idLog;

    @ManyToOne // relación: muchos logs pertenecen a un empleado
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @Column(nullable = false, length = 200)
    private String accion;

    @Column(nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP") // se deja el timestamp de cuando ocurre el evento
    private LocalDateTime fecha;

    // Constructor vacío
    public LogAcciones() {}

    // Constructor con parámetros
    public LogAcciones(Empleado empleado, String accion, LocalDateTime fecha) {
        this.empleado = empleado;
        this.accion = accion;
        this.fecha = fecha;
    }

    // Getters y Setters: leer y modificar
    public Long getIdLog() {
        return idLog;
    }

    public void setIdLog(Long idLog) {
        this.idLog = idLog;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
