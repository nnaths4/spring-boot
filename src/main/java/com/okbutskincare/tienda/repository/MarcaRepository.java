package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
// importo los tipos de datos de la entidad

@Repository
// marca la interfaz como componente Spring
public interface MarcaRepository extends JpaRepository<Marca, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Marca es la entidad y Long el tipo de dato

    Optional<Marca> findByNombreIgnoreCase(String nombre); // busqueda ignorando Case sensibility
    boolean existsByNombreIgnoreCase(String nombre); // validación de no duplicar nombre

    // Para traer la marca y sus productos en una sola consulta
    @Query("select m from Marca m left join fetch m.productos where m.idMarca = :id")
            // es el equivalente a una query en SQL para devolver resultados
    Optional<Marca> findByIdWithProducts(@Param("id") Long id);
}
