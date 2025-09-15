package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.MetodoPagoRepository;
import com.okbutskincare.tienda.service.MetodoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class MetodoPagoServiceImpl implements MetodoPagoService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private MetodoPagoRepository metodoPagoRepository;

    // Métodos CRUD
    @Override
    public List<MetodoPago> listarTodos() {
        return metodoPagoRepository.findAll();
    }

    @Override
    public Optional<MetodoPago> buscarPorId(Long id) {
        return metodoPagoRepository.findById(id);
    }

    @Override
    public Optional<MetodoPago> buscarPorNombre(String nombre) {
        return metodoPagoRepository.findByNombre(nombre);
    }

    @Override
    public MetodoPago guardar(MetodoPago metodoPago) {
        return metodoPagoRepository.save(metodoPago);
    }

    @Override
    public void eliminar(Long id) {
        metodoPagoRepository.deleteById(id);
    }
}
