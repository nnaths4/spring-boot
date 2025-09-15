package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface CompraRepository extends JpaRepository<Compra, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Compra es la entidad y Long el tipo de dato

    // Buscar compras por proveedor
    List<Compra> findByProveedor(Proveedor proveedor);

    // Buscar compras en un rango de fechas
    List<Compra> findByFechaCompraBetween(LocalDate inicio, LocalDate fin);

    // Buscar compras cuyo costo total sea mayor a cierto valor
    List<Compra> findByCostoTotalGreaterThan(BigDecimal monto);

    // Consultar compras por proveedor en un rango de fechas (query personalizada)
    @Query("SELECT c FROM Compra c WHERE c.proveedor.idProveedor = :idProveedor AND c.fechaCompra BETWEEN :inicio AND :fin")
            // query: c es alias de Compra, buscar donde el idProveedor sea el de la busqueda y la fecha de compra este entre dos fechas de busqueda
    List<Compra> buscarPorProveedorYFechas(@Param("idProveedor") Integer idProveedor,
                                           @Param("inicio") LocalDate inicio,
                                           @Param("fin") LocalDate fin);
    // Listar (leer) resultados, Param enlaza el método con la variable de la query
}
