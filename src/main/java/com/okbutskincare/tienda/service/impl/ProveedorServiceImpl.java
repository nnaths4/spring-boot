package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.ProveedorRepository;
import com.okbutskincare.tienda.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class ProveedorServiceImpl implements ProveedorService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private ProveedorRepository proveedorRepository;

    // Métodos CRUD
    @Override
    public List<Proveedor> listarTodos() {
        return proveedorRepository.findAll();
    }

    @Override
    public Optional<Proveedor> buscarPorId(Long idProveedor) {
        return proveedorRepository.findById(idProveedor);
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public void eliminar(Long idProveedor) {
        proveedorRepository.deleteById(idProveedor);
    }

    @Override
    public Optional<Proveedor> buscarPorNombre(String nombre) {
        return proveedorRepository.findByNombre(nombre);
    }

    @Override
    public List<Proveedor> buscarPorNombreContiene(String keyword) {
        return proveedorRepository.findByNombreContainingIgnoreCase(keyword);
    }

    @Override
    public Optional<Proveedor> buscarPorEmail(String email) {
        return proveedorRepository.findByEmail(email);
    }

    @Override
    public Optional<Proveedor> buscarPorWeb(String web) {
        return proveedorRepository.findByWeb(web);
    }
}
