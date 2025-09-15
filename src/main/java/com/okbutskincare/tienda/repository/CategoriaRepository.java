package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos de la entidad

@Repository
// marca la interfaz como componente Spring
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Categoria es la entidad y Long el tipo de dato

    Optional<Categoria> findByNombreIgnoreCase(String nombre); // busqueda ignorando Case sensibility
    boolean existsByNombreIgnoreCase(String nombre); // validación de no duplicar nombre

    // Categorías asociadas a un producto (vía tabla intermedia ProductoCategoria)
    @Query("select pc.categoria from com.okbutskincare.tienda.model.ProductoCategoria pc where pc.producto.idProducto = :productoId")
            // es el equivalente a una query en SQL para devolver resultados
    List<Categoria> findCategoriasByProductoId(@Param("productoId") Long productoId);
}
