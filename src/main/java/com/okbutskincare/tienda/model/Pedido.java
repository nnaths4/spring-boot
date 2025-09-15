package com.okbutskincare.tienda.model;

import jakarta.persistence.*;
// importar las anotaciones de JPA (relacion con BD)
import java.time.LocalDate;
// para poder usar fechas

@Entity
// marca la clase como una entidad JPA (es equivalente a una tabla en la BD)
@Table(name = "Pedido")
// le dice el nombre exacto de la tabla en Mysql
public class Pedido {

    @Id
    // esta columna es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // anuncia que la BD generara el ID automaticamente (auto_increment)
    @Column(name = "id_pedido")
    // relaciona el atributo con la columna real de la tabla
    private Long idPedido;

    @Column(name = "fecha_pedido", nullable = false) // no puede ser null
    private LocalDate fechaPedido;

    @ManyToOne // relación: muchos pedidos pueden pertenecer a un cliente
    @JoinColumn(name = "id_cliente", nullable = false) // no puede ser null
    private Cliente cliente;

    @ManyToOne // relación: muchos pedidos pueden pertenecer a un método de pago
    @JoinColumn(name = "id_metodo_pago", nullable = false) // no puede ser null
    private MetodoPago metodoPago;

    // Constructor vacío
    public Pedido() {}

    // Getters y Setters
    public Long getIdPedido() { return idPedido; }
    public void setIdPedido(Long idPedido) { this.idPedido = idPedido; }
    public LocalDate getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDate fechaPedido) { this.fechaPedido = fechaPedido; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public MetodoPago getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPago metodoPago) { this.metodoPago = metodoPago; }
}
