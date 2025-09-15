package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Cliente;
import com.okbutskincare.tienda.repository.CarritoRepository;
import com.okbutskincare.tienda.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarritoServiceImpl implements CarritoService {

    @Autowired
    private CarritoRepository carritoRepository;

    @Override
    public List<Carrito> obtenerTodos() {
        return carritoRepository.findAll();
    }

    @Override
    public Optional<Carrito> obtenerPorId(Long id) {
        return carritoRepository.findById(id);
    }

    @Override
    public Carrito guardar(Carrito carrito) {
        return carritoRepository.save(carrito);
    }

    @Override
    public void eliminar(Long id) {
        carritoRepository.deleteById(id);
    }

    @Override
    public List<Carrito> buscarPorCliente(Cliente cliente) {
        return carritoRepository.findByCliente(cliente);
    }
}