package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.CompraDetalle;
import com.okbutskincare.tienda.model.CompraDetalleId;
import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.CompraDetalleRepository;
import com.okbutskincare.tienda.service.CompraDetalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class CompraDetalleServiceImpl implements CompraDetalleService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private CompraDetalleRepository compraDetalleRepository;

    // Métodos CRUD
    @Override
    public List<CompraDetalle> listarTodos() {
        return compraDetalleRepository.findAll();
    }

    @Override
    public Optional<CompraDetalle> buscarPorId(CompraDetalleId id) {
        return compraDetalleRepository.findById(id);
    }

    @Override
    public CompraDetalle guardar(CompraDetalle compraDetalle) {
        return compraDetalleRepository.save(compraDetalle);
    }

    @Override
    public void eliminar(CompraDetalleId id) {
        compraDetalleRepository.deleteById(id);
    }

    @Override
    public List<CompraDetalle> buscarPorCompra(Compra compra) {
        return compraDetalleRepository.findByCompra(compra);
    }

    @Override
    public List<CompraDetalle> buscarPorProducto(Producto producto) {
        return compraDetalleRepository.findByProducto(producto);
    }

    @Override
    public List<CompraDetalle> buscarPorCantidadMayor(int cantidad) {
        return compraDetalleRepository.findByCantidadGreaterThan(cantidad);
    }
}
