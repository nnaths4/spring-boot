package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface MetodoPagoService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<MetodoPago> listarTodos();
    Optional<MetodoPago> buscarPorId(Long id);
    Optional<MetodoPago> buscarPorNombre(String nombre);
    MetodoPago guardar(MetodoPago metodoPago);
    void eliminar(Long id);
}
