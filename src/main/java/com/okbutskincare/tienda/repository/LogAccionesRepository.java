package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.LogAcciones;
import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface LogAccionesRepository extends JpaRepository<LogAcciones, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, LogAcciones es la entidad y Long el tipo de dato

    // Buscar todos los logs de un empleado
    List<LogAcciones> findByEmpleado(Empleado empleado);

    // Buscar logs en un rango de fechas
    List<LogAcciones> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);

    // Buscar logs de un empleado en un rango de fechas
    @Query("SELECT l FROM LogAcciones l WHERE l.empleado.idEmpleado = :idEmpleado AND l.fecha BETWEEN :inicio AND :fin")
            // query: 1 es alias de LogAcciones, buscar donde el idEmpleado sea el de la busqueda y la fecha este entre dos fechas de busqueda
    List<LogAcciones> buscarPorEmpleadoYFechas(@Param("idEmpleado") Long idEmpleado,
                                               @Param("inicio") LocalDateTime inicio,
                                               @Param("fin") LocalDateTime fin);
    // Listar (leer) resultados, Param enlaza el método con la variable de la query

    // Buscar logs por palabra clave en la acción (ej, inicio de sesión)
    List<LogAcciones> findByAccionContainingIgnoreCase(String keyword);
}
