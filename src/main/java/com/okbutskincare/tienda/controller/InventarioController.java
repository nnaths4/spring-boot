package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Inventario;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/inventario")
// controlador para manejar solicitudes relacionadas con inventario
public class InventarioController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private InventarioService inventarioService;

    // Obtener todo el inventario
    @GetMapping
    public List<Inventario> getAllInventario() {
        return inventarioService.listarTodos();
    }

    // Buscar inventario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Inventario> getInventarioById(@PathVariable Long id) {
        Optional<Inventario> inventario = inventarioService.buscarPorId(id);
        return inventario.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Buscar inventario por producto
    @GetMapping("/producto/{productoId}")
    public ResponseEntity<Inventario> getInventarioByProducto(@PathVariable Long productoId) {
        Optional<Inventario> inventario = inventarioService.buscarPorProducto(productoId);
        return inventario.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear nuevo inventario
    @PostMapping
    public Inventario createInventario(@RequestBody Inventario inventario) {
        return inventarioService.guardar(inventario);
    }

    // Disminuir stock
    @PutMapping("/disminuirStock/{productoId}")
    public ResponseEntity<String> disminuirStock(@PathVariable Long productoId, @RequestParam int cantidad) {
        boolean actualizado = inventarioService.disminuirStock(productoId, cantidad);
        if (actualizado) {
            return ResponseEntity.ok("Stock disminuido correctamente");
        } else {
            return ResponseEntity.badRequest().body("No se pudo disminuir el stock (stock insuficiente o producto no encontrado)");
        }
    }

    // Aumentar stock
    @PutMapping("/aumentarStock/{productoId}")
    public ResponseEntity<String> aumentarStock(@PathVariable Long productoId, @RequestParam int cantidad) {
        boolean actualizado = inventarioService.aumentarStock(productoId, cantidad);
        if (actualizado) {
            return ResponseEntity.ok("Stock aumentado correctamente");
        } else {
            return ResponseEntity.badRequest().body("No se pudo aumentar el stock (producto no encontrado)");
        }
    }

    // Eliminar inventario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventario(@PathVariable Long id) {
        if (inventarioService.buscarPorId(id).isPresent()) {
            inventarioService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
