package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.EmpleadoRepository;
import com.okbutskincare.tienda.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class EmpleadoServiceImpl implements EmpleadoService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private EmpleadoRepository empleadoRepository;

    @Override
    public Empleado guardar(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    // Métodos CRUD
    @Override
    public Optional<Empleado> buscarPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    @Override
    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }

    @Override
    public Optional<Empleado> buscarPorEmail(String email) {
        return empleadoRepository.findByEmail(email);
    }

    @Override
    public boolean existePorEmail(String email) {
        return empleadoRepository.existsByEmail(email);
    }

    @Override
    public List<Empleado> buscarPorRol(String rol) {
        return empleadoRepository.findByRol(rol);
    }

    @Override
    public List<Empleado> buscarPorNombre(String nombre) {
        return empleadoRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
