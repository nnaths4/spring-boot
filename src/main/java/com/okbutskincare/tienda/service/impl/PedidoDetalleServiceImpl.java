package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.PedidoDetalle;
import com.okbutskincare.tienda.model.PedidoDetalleId;
import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.PedidoDetalleRepository;
import com.okbutskincare.tienda.service.PedidoDetalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class PedidoDetalleServiceImpl implements PedidoDetalleService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private PedidoDetalleRepository pedidoDetalleRepository;

    // Métodos CRUD
    @Override
    public List<PedidoDetalle> findAll() {
        return pedidoDetalleRepository.findAll();
    }

    @Override
    public Optional<PedidoDetalle> findById(Long idPedido, Long idProducto) {
        PedidoDetalleId id = new PedidoDetalleId(idPedido, idProducto);
        return pedidoDetalleRepository.findById(id);
    }

    @Override
    public PedidoDetalle save(PedidoDetalle pedidoDetalle) {
        return pedidoDetalleRepository.save(pedidoDetalle);
    }

    @Override
    public void deleteById(Long idPedido, Long idProducto) {
        PedidoDetalleId id = new PedidoDetalleId(idPedido, idProducto);
        pedidoDetalleRepository.deleteById(id);
    }

    @Override
    public List<PedidoDetalle> findByPedido(Pedido pedido) {
        return pedidoDetalleRepository.findByPedido(pedido);
    }

    @Override
    public List<PedidoDetalle> findByProducto(Producto producto) {
        return pedidoDetalleRepository.findByProducto(producto);
    }
}
