package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Marca;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.MarcaRepository;
import com.okbutskincare.tienda.service.MarcaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class MarcaServiceImpl implements MarcaService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private final MarcaRepository marcaRepository;

    public MarcaServiceImpl(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    // Métodos CRUD
    @Override
    public List<Marca> listarTodas() {
        return marcaRepository.findAll();
    }

    @Override
    public Optional<Marca> buscarPorId(Long id) {
        return marcaRepository.findById(id);
    }

    @Override
    public Marca guardar(Marca marca) {
        return marcaRepository.save(marca);
    }

    @Override
    public void eliminar(Long id) {
        marcaRepository.deleteById(id);
    }

    @Override
    public Optional<Marca> buscarPorNombre(String nombre) {
        return marcaRepository.findByNombreIgnoreCase(nombre);
    }
}
