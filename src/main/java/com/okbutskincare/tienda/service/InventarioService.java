// InventarioService.java
package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Inventario;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface InventarioService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Inventario> listarTodos();
    Optional<Inventario> buscarPorId(Long id);
    Inventario guardar(Inventario inventario);
    void eliminar(Long id);
    Optional<Inventario> buscarPorProducto(Long idProducto);
    
    
    boolean disminuirStock(Long productoId, Integer cantidad);
    boolean aumentarStock(Long productoId, Integer cantidad);
}
