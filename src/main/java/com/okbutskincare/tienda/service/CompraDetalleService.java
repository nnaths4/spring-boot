package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.CompraDetalle;
import com.okbutskincare.tienda.model.CompraDetalleId;
import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface CompraDetalleService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<CompraDetalle> listarTodos();
    Optional<CompraDetalle> buscarPorId(CompraDetalleId id);
    CompraDetalle guardar(CompraDetalle compraDetalle);
    void eliminar(CompraDetalleId id);

    // Métodos personalizados
    List<CompraDetalle> buscarPorCompra(Compra compra);
    List<CompraDetalle> buscarPorProducto(Producto producto);
    List<CompraDetalle> buscarPorCantidadMayor(int cantidad);
}
