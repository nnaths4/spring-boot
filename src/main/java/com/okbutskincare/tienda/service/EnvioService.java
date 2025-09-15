package com.okbutskincare.tienda.service;

import com.okbutskincare.tienda.model.Envio;
import com.okbutskincare.tienda.model.Pedido;
// importo las entidades que tienen que ver en el service
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

public interface EnvioService {
    // en service la clase no tiene implementación, sino que son métodos que deben cumplirse en una clase
    List<Envio> listarTodos();
    Optional<Envio> buscarPorId(Long id);
    Optional<Envio> buscarPorPedido(Pedido pedido);
    List<Envio> buscarPorTransportadora(String transportadora);
    List<Envio> buscarPorEstado(String estado);
    Envio guardar(Envio envio);
    void eliminar(Long id);
}
