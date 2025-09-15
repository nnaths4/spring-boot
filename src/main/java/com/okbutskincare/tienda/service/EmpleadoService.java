package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface EmpleadoService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    Empleado guardar(Empleado empleado);
    Optional<Empleado> buscarPorId(Long id);
    List<Empleado> listarTodos();
    void eliminar(Long id);

    // Métodos personalizados
    Optional<Empleado> buscarPorEmail(String email);
    boolean existePorEmail(String email);
    List<Empleado> buscarPorRol(String rol);
    List<Empleado> buscarPorNombre(String nombre);
}
