package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.CarritoDetalle;
import com.okbutskincare.tienda.model.CarritoDetalleId;
import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface CarritoDetalleRepository extends JpaRepository<CarritoDetalle, CarritoDetalleId> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, CarritoDetalle es la entidad y CarritoDetalleId es el objeto=tipo de dato

    // Obtener los detalles de un carrito específico
    List<CarritoDetalle> findByCarrito(Carrito carrito);

    // Buscar si un producto ya está en el carrito
    List<CarritoDetalle> findByProducto(Producto producto);
}
