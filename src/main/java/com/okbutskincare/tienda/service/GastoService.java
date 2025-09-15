package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Gasto;
// importo las entidades que tienen que ver en el service
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface GastoService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    Gasto guardar(Gasto gasto);
    Optional<Gasto> buscarPorId(Long id);
    List<Gasto> listarTodos();
    void eliminar(Long id);

    // Métodos personalizados:
    List<Gasto> buscarPorCategoria(String categoria);
    List<Gasto> buscarPorFechas(LocalDate inicio, LocalDate fin);
    List<Gasto> buscarPorMontoMayor(BigDecimal monto);
    BigDecimal calcularTotalPorCategoriaYFechas(String categoria, LocalDate inicio, LocalDate fin);
}
