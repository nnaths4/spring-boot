package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.PedidoDetalle;
import com.okbutskincare.tienda.model.PedidoDetalleId;
import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface PedidoDetalleService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase

    List<PedidoDetalle> findAll();
    Optional<PedidoDetalle> findById(Long idPedido, Long idProducto);
    PedidoDetalle save(PedidoDetalle pedidoDetalle);
    void deleteById(Long idPedido, Long idProducto);

    // métodos personalizados
    List<PedidoDetalle> findByPedido(Pedido pedido);
    List<PedidoDetalle> findByProducto(Producto producto);
}
