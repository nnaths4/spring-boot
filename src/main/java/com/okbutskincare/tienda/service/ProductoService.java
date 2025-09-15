package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional; // esto es para definir que un elemento (ej. busqueda de un id) puede o no existir
// importo los tipos de datos que hay en la entidad

public interface ProductoService { // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Producto> listarTodos(); // listar todos los productos
    Optional<Producto> buscarPorId(Long id);
    Producto guardar(Producto producto); // guarda o actualiza un producto
    void eliminar(Long id); // elimina un producto por ID

    // Consultas personalizadas
    List<Producto> buscarPorNombre(String nombre);
    List<Producto> buscarPorMarca(Long idMarca);
    List<Producto> buscarPorCategoria(Long idCategoria);
}
