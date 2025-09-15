package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.PedidoDetalle;
import com.okbutskincare.tienda.model.PedidoDetalleId;
import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface PedidoDetalleRepository extends JpaRepository<PedidoDetalle, PedidoDetalleId> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, PedidoDetalle es la entidad y PedidooDetalleId es el objeto=tipo de dato

    // Detalles de un pedido
    List<PedidoDetalle> findByPedido(Pedido pedido);

    // Buscar pedidos por producto
    List<PedidoDetalle> findByProducto(Producto producto);
}
