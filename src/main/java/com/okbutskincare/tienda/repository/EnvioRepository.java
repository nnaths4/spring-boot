package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Envio;
import com.okbutskincare.tienda.model.Pedido;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface EnvioRepository extends JpaRepository<Envio, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Envio es la entidad y Long el tipo de dato

    // Buscar envío por pedido
    Optional<Envio> findByPedido(Pedido pedido);

    // Buscar envíos por transportadora
    List<Envio> findByTransportadora(String transportadora);

    // Buscar envíos por estado
    List<Envio> findByEstado(String estado);
}
