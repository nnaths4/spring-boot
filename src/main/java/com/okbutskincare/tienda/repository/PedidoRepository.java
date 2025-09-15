package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Cliente;
import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Pedido es la entidad y Long el tipo de dato

    // Buscar pedidos de un cliente
    List<Pedido> findByCliente(Cliente cliente);

    // Buscar pedidos por método de pago
    List<Pedido> findByMetodoPago(MetodoPago metodoPago);

    // Buscar pedidos en un rango de fechas
    List<Pedido> findByFechaPedidoBetween(LocalDate inicio, LocalDate fin);

    // Consultar pedidos de un cliente en un rango de fechas
    @Query("SELECT p FROM Pedido p WHERE p.cliente.idCliente = :idCliente AND p.fechaPedido BETWEEN :inicio AND :fin")
            // query: p es alias de Pedido = select donde idCliente sea el de la busqueda y la fecha esté entre dos fechas de busqueda
    List<Pedido> buscarPedidosClientePorFechas(@Param("idCliente") String idCliente,
                                               @Param("inicio") LocalDate inicio,
                                               @Param("fin") LocalDate fin);
    // Listar (leer) resultados, Param enlaza el método con la variable de la query
}
