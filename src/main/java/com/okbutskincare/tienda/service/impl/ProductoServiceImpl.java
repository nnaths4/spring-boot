package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.ProductoRepository;
import com.okbutskincare.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional; // esto es para definir que un elemento (ej. busqueda de un id) puede o no existir
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class ProductoServiceImpl implements ProductoService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private ProductoRepository productoRepository;

    // Métodos CRUD
    
    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Producto> buscarPorMarca(Long idMarca) {
        return productoRepository.findByMarca_IdMarca(idMarca);
    }

    @Override
    public List<Producto> buscarPorCategoria(Long idCategoria) {
        return productoRepository.findByCategoriaId(idCategoria);
    }
}
