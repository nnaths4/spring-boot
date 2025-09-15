package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.CompraRepository;
import com.okbutskincare.tienda.service.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class CompraServiceImpl implements CompraService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private CompraRepository compraRepository;

    // Métodos CRUD
    @Override
    public List<Compra> listarTodas() {
        return compraRepository.findAll();
    }

    @Override
    public Optional<Compra> buscarPorId(Long idCompra) {
        return compraRepository.findById(idCompra);
    }

    @Override
    public Compra guardar(Compra compra) {
        return compraRepository.save(compra);
    }

    @Override
    public void eliminar(Long idCompra) {
        compraRepository.deleteById(idCompra);
    }

    @Override
    public List<Compra> buscarPorProveedor(Proveedor proveedor) {
        return compraRepository.findByProveedor(proveedor);
    }

    @Override
    public List<Compra> buscarPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return compraRepository.findByFechaCompraBetween(inicio, fin);
    }

    @Override
    public List<Compra> buscarPorCostoMayor(BigDecimal monto) {
        return compraRepository.findByCostoTotalGreaterThan(monto);
    }

    @Override
    public List<Compra> buscarPorProveedorYFechas(Long idProveedor, LocalDate inicio, LocalDate fin) {
        return compraRepository.buscarPorProveedorYFechas(idProveedor.intValue(), inicio, fin);
    }
}
