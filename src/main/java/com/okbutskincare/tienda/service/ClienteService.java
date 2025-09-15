package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface ClienteService {
     // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Cliente> obtenerTodos();
    Optional<Cliente> obtenerPorId(String id);
    Cliente guardar(Cliente cliente);
    void eliminar(String id);

    Optional<Cliente> buscarPorEmail(String email);
    List<Cliente> buscarPorCiudad(String ciudad);
    List<Cliente> buscarPorDepartamento(String departamento);
    List<Cliente> buscarPorNombre(String keyword);
}
