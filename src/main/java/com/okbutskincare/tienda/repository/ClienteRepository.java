package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface ClienteRepository extends JpaRepository<Cliente, String> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Cliente es la entidad y Spring el tipo de dato (por ser la cedula)

    // Buscar por email
    Optional<Cliente> findByEmail(String email);

    // Buscar clientes por ciudad
    List<Cliente> findByCiudad(String ciudad);

    // Buscar clientes por departamento
    List<Cliente> findByDepartamento(String departamento);

    // Buscar clientes por nombre o apellidos (consulta personalizada)
    @Query("SELECT c FROM Cliente c WHERE c.nombres LIKE %:keyword% OR c.primerApellido LIKE %:keyword% OR c.segundoApellido LIKE %:keyword%")
            // query: c es el alias de Cliente, buscar donde el nombre sea la busqueda o el primer apellido sea la busqueda, etc
    List<Cliente> buscarPorNombre(@Param("keyword") String keyword);
    // listar (leer) resultados, Param enlaza el método con la variable de la query
}
