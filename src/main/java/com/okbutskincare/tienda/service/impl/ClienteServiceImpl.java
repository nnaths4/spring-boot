package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.ClienteRepository;
import com.okbutskincare.tienda.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class ClienteServiceImpl implements ClienteService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private ClienteRepository clienteRepository;

    @Override
    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> obtenerPorId(String id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public void eliminar(String id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public Optional<Cliente> buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    @Override
    public List<Cliente> buscarPorCiudad(String ciudad) {
        return clienteRepository.findByCiudad(ciudad);
    }

    @Override
    public List<Cliente> buscarPorDepartamento(String departamento) {
        return clienteRepository.findByDepartamento(departamento);
    }

    @Override
    public List<Cliente> buscarPorNombre(String keyword) {
        return clienteRepository.buscarPorNombre(keyword);
    }
}
