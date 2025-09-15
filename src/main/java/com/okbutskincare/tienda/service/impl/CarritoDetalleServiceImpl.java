package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.CarritoDetalle;
import com.okbutskincare.tienda.model.CarritoDetalleId;
import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.CarritoDetalleRepository;
import com.okbutskincare.tienda.service.CarritoDetalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class CarritoDetalleServiceImpl implements CarritoDetalleService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private CarritoDetalleRepository carritoDetalleRepository;

    @Override
    public List<CarritoDetalle> findAll() {
        return carritoDetalleRepository.findAll();
    }

    @Override
    public Optional<CarritoDetalle> findById(Long idCarrito, Long idProducto) {
        CarritoDetalleId id = new CarritoDetalleId(idCarrito, idProducto);
        return carritoDetalleRepository.findById(id);
    }

    @Override
    public CarritoDetalle save(CarritoDetalle carritoDetalle) {
        return carritoDetalleRepository.save(carritoDetalle);
    }

    @Override
    public void deleteById(Long idCarrito, Long idProducto) {
        CarritoDetalleId id = new CarritoDetalleId(idCarrito, idProducto);
        carritoDetalleRepository.deleteById(id);
    }

    @Override
    public List<CarritoDetalle> findByCarrito(Carrito carrito) {
        return carritoDetalleRepository.findByCarrito(carrito);
    }

    @Override
    public List<CarritoDetalle> findByProducto(Producto producto) {
        return carritoDetalleRepository.findByProducto(producto);
    }
}
