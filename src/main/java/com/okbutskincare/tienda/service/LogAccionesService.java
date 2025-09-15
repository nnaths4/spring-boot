package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.LogAcciones;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.model.Empleado;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface LogAccionesService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    LogAcciones guardar(LogAcciones log);
    Optional<LogAcciones> buscarPorId(Long id);
    List<LogAcciones> listarTodos();
    void eliminar(Long id);

    // Métodos personalizados:
    List<LogAcciones> buscarPorEmpleado(Empleado empleado);
    List<LogAcciones> buscarPorFechas(LocalDateTime inicio, LocalDateTime fin);
    List<LogAcciones> buscarPorEmpleadoYFechas(Long idEmpleado, LocalDateTime inicio, LocalDateTime fin);
    List<LogAcciones> buscarPorAccion(String keyword);
}
