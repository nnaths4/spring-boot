package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos de la entidad

@Repository
// marca la interfaz como componente Spring
public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Inventario es la entidad y Long el tipo de dato

    // Buscar inventario por id de producto
    Optional<Inventario> findByProducto_IdProducto(Long productoId);

    // Listar inventarios con stock por debajo de un umbral
    List<Inventario> findByStockActualLessThanEqual(Integer umbral);

    // Incrementar / decrementar stock (operaciones con JPQL)
    @Modifying
    // indica que la query cambia datos (no es solo lectura)
    @Transactional
    // asegura que la operación se ejecute dentro de una transacción
    @Query("update Inventario i set i.stockActual = i.stockActual - :cantidad where i.producto.idProducto = :productoId and i.stockActual >= :cantidad")
            // hace el equivalente a un query de SQL para devolver resultados
    int decreaseStock(@Param("productoId") Long productoId, @Param("cantidad") Integer cantidad);
    // Param enlaza el método con la variable de la query

    @Modifying
    @Transactional
    @Query("update Inventario i set i.stockActual = i.stockActual + :cantidad where i.producto.idProducto = :productoId")
    int increaseStock(@Param("productoId") Long productoId, @Param("cantidad") Integer cantidad);
}
