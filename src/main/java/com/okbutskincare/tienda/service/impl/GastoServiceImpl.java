package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Gasto;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.GastoRepository;
import com.okbutskincare.tienda.service.GastoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class GastoServiceImpl implements GastoService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private GastoRepository gastoRepository;

    @Override
    // Métodos CRUD
    public Gasto guardar(Gasto gasto) {
        return gastoRepository.save(gasto);
    }

    @Override
    public Optional<Gasto> buscarPorId(Long id) {
        return gastoRepository.findById(id);
    }

    @Override
    public List<Gasto> listarTodos() {
        return gastoRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        gastoRepository.deleteById(id);
    }

    @Override
    public List<Gasto> buscarPorCategoria(String categoria) {
        return gastoRepository.findByCategoria(categoria);
    }

    @Override
    public List<Gasto> buscarPorFechas(LocalDate inicio, LocalDate fin) {
        return gastoRepository.findByFechaBetween(inicio, fin);
    }

    @Override
    public List<Gasto> buscarPorMontoMayor(BigDecimal monto) {
        return gastoRepository.findByMontoGreaterThan(monto);
    }

    @Override
    public BigDecimal calcularTotalPorCategoriaYFechas(String categoria, LocalDate inicio, LocalDate fin) {
        return gastoRepository.calcularTotalPorCategoriaYFechas(categoria, inicio, fin);
    }
}
