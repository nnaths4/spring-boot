package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Envio")
// le dice el nombre exacto de la tabla en Mysql
public class Envio {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_envio")
    // relaciona el atributo con la columna real de la tabla
    private Long idEnvio;

    @OneToOne // relación 1:1 :un envío se relaciona con un solo pedido
    @JoinColumn(name = "id_pedido", nullable = false) // por eso mismo el id del pedido no puede ser null
    private Pedido pedido;

    @Column(name = "guia_envio", nullable = false, unique = true, length = 50) // la guía de envío no puede ser Null
    private String guiaEnvio;

    @Column(nullable = false, length = 100) // no puede ser null
    private String transportadora;

    @Column(length = 50) // por default se pone Pendiente, luego el empleado lo actualiza
    private String estado = "Pendiente";

    // Constructor vacío
    public Envio() {}

    // Getters y Setters: leer y modificar
    public Long getIdEnvio() { return idEnvio; }
    public void setIdEnvio(Long idEnvio) { this.idEnvio = idEnvio; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public String getGuiaEnvio() { return guiaEnvio; }
    public void setGuiaEnvio(String guiaEnvio) { this.guiaEnvio = guiaEnvio; }
    public String getTransportadora() { return transportadora; }
    public void setTransportadora(String transportadora) { this.transportadora = transportadora; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
