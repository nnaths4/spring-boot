package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Producto es la entidad y Long el tipo de dato

    // Buscar por nombre exacto
    Optional<Proveedor> findByNombre(String nombre);

    // Buscar proveedores que contengan una palabra clave en el nombre
    List<Proveedor> findByNombreContainingIgnoreCase(String keyword); // ignorando case sensitivity

    // Buscar por email
    Optional<Proveedor> findByEmail(String email);

    // Buscar por web
    Optional<Proveedor> findByWeb(String web);
}
