package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Producto;
import com.okbutskincare.tienda.model.ProductoCategoria;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
// importo utilidades de spring boot
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Producto es la entidad y Long el tipo de dato

    // Búsquedas personalizadas: 1. por nombre (contiene ignore case)
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
    Page<Producto> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    // 2. Por marca
    List<Producto> findByMarca_IdMarca(Long idMarca);
    Page<Producto> findByMarca_IdMarca(Long idMarca, Pageable pageable); // pageable devuelve una página 

    // 3. Por rango de precio de venta
    List<Producto> findByPrecioVentaBetween(BigDecimal min, BigDecimal max);
    Page<Producto> findByPrecioVentaBetween(BigDecimal min, BigDecimal max, Pageable pageable);

    // Productos por categoría (usando la tabla intermedia ProductoCategoria)
    @Query("select pc.producto from ProductoCategoria pc where pc.categoria.idCategoria = :categoriaId")
            // hace el equivalente a un query de SQL para devolver resultados
    List<Producto> findByCategoriaId(@Param("categoriaId") Long categoriaId);

    @Query("select pc.producto from ProductoCategoria pc where pc.categoria.idCategoria = :categoriaId")
    Page<Producto> findByCategoriaId(@Param("categoriaId") Long categoriaId, Pageable pageable);

    // Productos disponibles (es decir con stock) y productos con bajo inventario (stock por debajo del stock minimo)
    @Query("select i.producto from com.okbutskincare.tienda.model.Inventario i where i.stockActual > 0")
    List<Producto> findAvailableProducts();

    @Query("select i.producto from com.okbutskincare.tienda.model.Inventario i where i.stockActual <= i.stockMinimo")
    List<Producto> findLowStockProducts();

    // Update directo del precio
    @Modifying
    // indica que la query cambia datos (no es solo lectura)
    @Transactional
    // asegura que la operación se ejecute dentro de una transacción
    @Query("update Producto p set p.precioVenta = :precio where p.idProducto = :id")
    int updatePrecioVenta(@Param("id") Long id, @Param("precio") BigDecimal precio);
    // Listar (leer) resultados, Param enlaza el método con la variable de la query
}
