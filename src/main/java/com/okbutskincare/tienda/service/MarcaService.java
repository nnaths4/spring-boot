package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Marca;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface MarcaService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Marca> listarTodas();
    Optional<Marca> buscarPorId(Long id);
    Marca guardar(Marca marca);
    void eliminar(Long id);
    Optional<Marca> buscarPorNombre(String nombre);
}
