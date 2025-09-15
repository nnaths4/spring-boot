package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Categoria;
import com.okbutskincare.tienda.model.Producto;
import com.okbutskincare.tienda.model.ProductoCategoria;
import com.okbutskincare.tienda.model.ProductoCategoriaId;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
// importo los tipos de datos de la entidad

@Repository
// marca la interfaz como componente Spring
public interface ProductoCategoriaRepository extends JpaRepository<ProductoCategoria, ProductoCategoriaId> { // en este caso no es Long sino el objeto --
    // -- que es la clave primaria, o sea ProductoCategoriaId

    List<ProductoCategoria> findByProducto_IdProducto(Long productoId); // método listar (leer) buscando por Id
    List<ProductoCategoria> findByCategoria_IdCategoria(Long categoriaId);

    @Query("select pc.categoria from ProductoCategoria pc where pc.producto.idProducto = :productoId")
    List<Categoria> findCategoriasByProductoId(@Param("productoId") Long productoId);

    @Query("select pc.producto from ProductoCategoria pc where pc.categoria.idCategoria = :categoriaId")
    List<Producto> findProductosByCategoriaId(@Param("categoriaId") Long categoriaId);

    // Eliminaciones por fk (Spring implementa la query)
    void deleteByProducto_IdProducto(Long productoId);
    void deleteByCategoria_IdCategoria(Long categoriaId);
}
