package com.okbutskincare.tienda.repository;

import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el repository
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
// importo los tipos de datos que hay en la entidad

@Repository
// marca la interfaz como componente Spring
public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    // le dice a Spring Data que cree la implementacion con los metodos CRUD basicos, Carrito es la entidad y Long el tipo de dato

    // Buscar carritos de un cliente
    List<Carrito> findByCliente(Cliente cliente);
}
