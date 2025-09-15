package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Empleado es la entidad y Long el tipo de dato

    // Buscar empleado por email
    Optional<Empleado> findByEmail(String email);

    // Verificar si ya existe un email registrado
    boolean existsByEmail(String email);

    // Buscar empleados por rol
    List<Empleado> findByRol(String rol);

    // Buscar empleados cuyo nombre contenga algo (para búsquedas rápidas en interfaz, ideal para el rol de gerente)
    List<Empleado> findByNombreContainingIgnoreCase(String nombre);
}
