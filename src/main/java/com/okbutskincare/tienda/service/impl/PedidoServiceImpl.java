package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Cliente;
import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.PedidoRepository;
import com.okbutskincare.tienda.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class PedidoServiceImpl implements PedidoService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private PedidoRepository pedidoRepository;

    // Métodos CRUD
    @Override
    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    @Override
    public Optional<Pedido> findById(Long idPedido) {
        return pedidoRepository.findById(idPedido);
    }

    @Override
    public Pedido save(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public void deleteById(Long idPedido) {
        pedidoRepository.deleteById(idPedido);
    }

    @Override
    public List<Pedido> findByCliente(Cliente cliente) {
        return pedidoRepository.findByCliente(cliente);
    }

    @Override
    public List<Pedido> findByMetodoPago(MetodoPago metodoPago) {
        return pedidoRepository.findByMetodoPago(metodoPago);
    }

    @Override
    public List<Pedido> findByFechaPedidoBetween(LocalDate inicio, LocalDate fin) {
        return pedidoRepository.findByFechaPedidoBetween(inicio, fin);
    }

    @Override
    public List<Pedido> buscarPedidosClientePorFechas(String idCliente, LocalDate inicio, LocalDate fin) {
        return pedidoRepository.buscarPedidosClientePorFechas(idCliente, inicio, fin);
    }
}
