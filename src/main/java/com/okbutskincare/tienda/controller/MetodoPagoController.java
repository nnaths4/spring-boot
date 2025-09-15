package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.MetodoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/metodos-pago")
// ruta base para todos los endpoints de la clase
public class MetodoPagoController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private MetodoPagoService metodoPagoService;

    // Crear método
    @PostMapping
    public ResponseEntity<MetodoPago> crearMetodoPago(@RequestBody MetodoPago metodoPago) {
        MetodoPago creado = metodoPagoService.guardar(metodoPago);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<MetodoPago>> listarTodos() {
        return ResponseEntity.ok(metodoPagoService.listarTodos());
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> obtenerPorId(@PathVariable Long id) {
        Optional<MetodoPago> metodo = metodoPagoService.buscarPorId(id);
        return metodo.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<MetodoPago> actualizarMetodoPago(@PathVariable Long id, @RequestBody MetodoPago metodoPago) {
        Optional<MetodoPago> existente = metodoPagoService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        metodoPago.setIdMetodoPago(id);
        MetodoPago actualizado = metodoPagoService.guardar(metodoPago);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMetodoPago(@PathVariable Long id) {
        Optional<MetodoPago> existente = metodoPagoService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        metodoPagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados
    @GetMapping("/buscar")
    public ResponseEntity<MetodoPago> buscarPorNombre(@RequestParam("nombre") String nombre) {
        Optional<MetodoPago> metodo = metodoPagoService.buscarPorNombre(nombre);
        return metodo.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

