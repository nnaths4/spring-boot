package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el service
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface CompraService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Compra> listarTodas();
    Optional<Compra> buscarPorId(Long idCompra);
    Compra guardar(Compra compra);
    void eliminar(Long idCompra);

    // Métodos personalizados
    List<Compra> buscarPorProveedor(Proveedor proveedor);
    List<Compra> buscarPorRangoFechas(LocalDate inicio, LocalDate fin);
    List<Compra> buscarPorCostoMayor(BigDecimal monto);
    List<Compra> buscarPorProveedorYFechas(Long idProveedor, LocalDate inicio, LocalDate fin);
}
