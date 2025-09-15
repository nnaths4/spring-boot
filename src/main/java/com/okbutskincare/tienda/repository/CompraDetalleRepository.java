package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.CompraDetalle;
import com.okbutskincare.tienda.model.CompraDetalleId;
import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface CompraDetalleRepository extends JpaRepository<CompraDetalle, CompraDetalleId> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, CompraDetalle es la entidad y CompraDetalleId es el objeto=tipo de dato

    // Buscar detalles por compra
    List<CompraDetalle> findByCompra(Compra compra);

    // Buscar todas las compras de un producto específico
    List<CompraDetalle> findByProducto(Producto producto);

    // Buscar por cantidad mínima
    List<CompraDetalle> findByCantidadGreaterThan(Integer cantidad);
}
