package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.ProductoCategoria;
import com.okbutskincare.tienda.model.ProductoCategoriaId;
// importo las entidades que tienen que ver en el service

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface ProductoCategoriaService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<ProductoCategoria> listarTodas();
    Optional<ProductoCategoria> buscarPorId(ProductoCategoriaId id);
    ProductoCategoria guardar(ProductoCategoria productoCategoria);
    void eliminar(ProductoCategoriaId id);
    List<ProductoCategoria> buscarPorProducto(Long idProducto);
    List<ProductoCategoria> buscarPorCategoria(Long idCategoria);
}
