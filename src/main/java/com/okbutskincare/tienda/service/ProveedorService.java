package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface ProveedorService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Proveedor> listarTodos();
    Optional<Proveedor> buscarPorId(Long idProveedor);
    Proveedor guardar(Proveedor proveedor);
    void eliminar(Long idProveedor);

    // Métodos personalizados
    Optional<Proveedor> buscarPorNombre(String nombre);
    List<Proveedor> buscarPorNombreContiene(String keyword);
    Optional<Proveedor> buscarPorEmail(String email);
    Optional<Proveedor> buscarPorWeb(String web);
}
