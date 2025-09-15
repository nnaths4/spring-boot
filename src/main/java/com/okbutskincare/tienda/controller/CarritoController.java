package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.CarritoService;
import com.okbutskincare.tienda.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/carritos")
// ruta base para todos los endpoints de la clase
public class CarritoController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private CarritoService carritoService;

    @Autowired
    private ClienteService clienteService;

    // Crear carrito
    @PostMapping
    public ResponseEntity<Carrito> crearCarrito(@RequestBody Carrito carrito) {
        Carrito creado = carritoService.guardar(carrito);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Carrito>> listarTodos() {
        List<Carrito> lista = carritoService.obtenerTodos();
        return ResponseEntity.ok(lista);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Carrito> obtenerPorId(@PathVariable Long id) {
        Optional<Carrito> carrito = carritoService.obtenerPorId(id);
        return carrito.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar carrito
    @PutMapping("/{id}")
    public ResponseEntity<Carrito> actualizarCarrito(@PathVariable Long id, @RequestBody Carrito carrito) {
        Optional<Carrito> existente = carritoService.obtenerPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        carrito.setIdCarrito(id);
        Carrito actualizado = carritoService.guardar(carrito);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar carrito
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCarrito(@PathVariable Long id) {
        Optional<Carrito> existente = carritoService.obtenerPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        carritoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Buscar por cliente
    @GetMapping("/buscar/cliente/{idCliente}")
    public ResponseEntity<List<Carrito>> buscarPorCliente(@PathVariable String idCliente) {
        Optional<Cliente> cliente = clienteService.obtenerPorId(idCliente);
        if (cliente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<Carrito> resultados = carritoService.buscarPorCliente(cliente.get());
        return ResponseEntity.ok(resultados);
    }
}
