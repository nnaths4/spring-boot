// InventarioServiceImpl.java
package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Inventario;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.InventarioRepository;
import com.okbutskincare.tienda.service.InventarioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class InventarioServiceImpl implements InventarioService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private final InventarioRepository inventarioRepository;

    public InventarioServiceImpl(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    // Métodos CRUD
    @Override
    public List<Inventario> listarTodos() {
        return inventarioRepository.findAll();
    }

    @Override
    public Optional<Inventario> buscarPorId(Long id) {
        return inventarioRepository.findById(id);
    }

    @Override
    public Inventario guardar(Inventario inventario) {
        return inventarioRepository.save(inventario);
    }

    @Override
    public void eliminar(Long id) {
        inventarioRepository.deleteById(id);
    }

    @Override
    public Optional<Inventario> buscarPorProducto(Long idProducto) {
        return inventarioRepository.findByProducto_IdProducto(idProducto);
    }

    @Override
    public boolean disminuirStock(Long productoId, Integer cantidad) {
        // Devuelve true si se actualizó al menos una fila
        return inventarioRepository.decreaseStock(productoId, cantidad) > 0;
    }

    @Override
    public boolean aumentarStock(Long productoId, Integer cantidad) {
        return inventarioRepository.increaseStock(productoId, cantidad) > 0;
    }
}
