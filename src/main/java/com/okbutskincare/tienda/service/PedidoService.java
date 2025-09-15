package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Cliente;
import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el service

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface PedidoService {
// en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Pedido> findAll();
    Optional<Pedido> findById(Long idPedido);
    Pedido save(Pedido pedido);
    void deleteById(Long idPedido);

    //  métodos personalizados
    List<Pedido> findByCliente(Cliente cliente);
    List<Pedido> findByMetodoPago(MetodoPago metodoPago);
    List<Pedido> findByFechaPedidoBetween(LocalDate inicio, LocalDate fin);
    List<Pedido> buscarPedidosClientePorFechas(String idCliente, LocalDate inicio, LocalDate fin);
}
