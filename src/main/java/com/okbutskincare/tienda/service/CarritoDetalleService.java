package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.CarritoDetalle;
import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface CarritoDetalleService {
// en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<CarritoDetalle> findAll();
    Optional<CarritoDetalle> findById(Long idCarrito, Long idProducto);
    CarritoDetalle save(CarritoDetalle carritoDetalle);
    void deleteById(Long idCarrito, Long idProducto);

    // métodos personalizados
    List<CarritoDetalle> findByCarrito(Carrito carrito);
    List<CarritoDetalle> findByProducto(Producto producto);
}
