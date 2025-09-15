package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Gasto;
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
public interface GastoRepository extends JpaRepository<Gasto, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Gasto es la entidad y Long el tipo de dato

    // Buscar gastos por categoría
    List<Gasto> findByCategoria(String categoria);

    // Buscar gastos en un rango de fechas
    List<Gasto> findByFechaBetween(LocalDate inicio, LocalDate fin);

    // Buscar gastos con monto mayor a cierto valor
    List<Gasto> findByMontoGreaterThan(BigDecimal monto);

    // Sumar el total de gastos por categoría en un rango de fechas
    @Query("SELECT SUM(g.monto) FROM Gasto g WHERE g.categoria = :categoria AND g.fecha BETWEEN :inicio AND :fin")
            // query: g es alias de Gasto, Sumar donde categoría sea la busqueda y la fecha este entre dos fechas de inicio y fin de busqueda
    BigDecimal calcularTotalPorCategoriaYFechas(@Param("categoria") String categoria,
                                               @Param("inicio") LocalDate inicio,
                                               @Param("fin") LocalDate fin);
    // Listar (leer) resultados, Param enlaza el método con la variable de la query
}
