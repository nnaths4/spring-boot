package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.ProductoCategoria;
import com.okbutskincare.tienda.model.ProductoCategoriaId;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.ProductoCategoriaRepository;
import com.okbutskincare.tienda.service.ProductoCategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class ProductoCategoriaServiceImpl implements ProductoCategoriaService {

    @Autowired
    // para inyectar dependencias del Repository
    private final ProductoCategoriaRepository productoCategoriaRepository;

    public ProductoCategoriaServiceImpl(ProductoCategoriaRepository productoCategoriaRepository) {
        this.productoCategoriaRepository = productoCategoriaRepository;
    }

    // Métodos CRUD
    @Override
    public List<ProductoCategoria> listarTodas() {
        return productoCategoriaRepository.findAll();
    }

    @Override
    public Optional<ProductoCategoria> buscarPorId(ProductoCategoriaId id) {
        return productoCategoriaRepository.findById(id);
    }

    @Override
    public ProductoCategoria guardar(ProductoCategoria productoCategoria) {
        return productoCategoriaRepository.save(productoCategoria);
    }

    @Override
    public void eliminar(ProductoCategoriaId id) {
        productoCategoriaRepository.deleteById(id);
    }

    @Override
    public List<ProductoCategoria> buscarPorProducto(Long idProducto) {
        return productoCategoriaRepository.findByProducto_IdProducto(idProducto);
    }

    @Override
    public List<ProductoCategoria> buscarPorCategoria(Long idCategoria) {
        return productoCategoriaRepository.findByCategoria_IdCategoria(idCategoria);
    }
}
