package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.Envio;
import com.okbutskincare.tienda.model.Pedido;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.EnvioRepository;
import com.okbutskincare.tienda.service.EnvioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class EnvioServiceImpl implements EnvioService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private EnvioRepository envioRepository;

    // Métodos CRUD
    @Override
    public List<Envio> listarTodos() {
        return envioRepository.findAll();
    }

    @Override
    public Optional<Envio> buscarPorId(Long id) {
        return envioRepository.findById(id);
    }

    @Override
    public Optional<Envio> buscarPorPedido(Pedido pedido) {
        return envioRepository.findByPedido(pedido);
    }

    @Override
    public List<Envio> buscarPorTransportadora(String transportadora) {
        return envioRepository.findByTransportadora(transportadora);
    }

    @Override
    public List<Envio> buscarPorEstado(String estado) {
        return envioRepository.findByEstado(estado);
    }

    @Override
    public Envio guardar(Envio envio) {
        return envioRepository.save(envio);
    }

    @Override
    public void eliminar(Long id) {
        envioRepository.deleteById(id);
    }
}
