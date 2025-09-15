package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface CarritoService {
    List<Carrito> obtenerTodos();
    Optional<Carrito> obtenerPorId(Long id);
    Carrito guardar(Carrito carrito);
    void eliminar(Long id);

    // Buscar carritos por cliente (pasando el objeto Cliente)
    List<Carrito> buscarPorCliente(Cliente cliente);
}