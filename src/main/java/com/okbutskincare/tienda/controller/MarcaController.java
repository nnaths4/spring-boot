package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Marca;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/marcas")
// controlador para manejar las solicitudes relacionadas con marcas
public class MarcaController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private MarcaService marcaService;

    // Obtener todas las marcas
    @GetMapping
    public List<Marca> listarMarcas() {
        return marcaService.listarTodas();
    }

    // Buscar marca por ID
    @GetMapping("/{id}")
    public ResponseEntity<Marca> obtenerPorId(@PathVariable Long id) {
        Optional<Marca> marca = marcaService.buscarPorId(id);
        return marca.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Buscar marca por nombre
    @GetMapping("/buscar")
    public ResponseEntity<Marca> obtenerPorNombre(@RequestParam String nombre) {
        Optional<Marca> marca = marcaService.buscarPorNombre(nombre);
        return marca.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear una nueva marca
    @PostMapping
    public Marca crearMarca(@RequestBody Marca marca) {
        return marcaService.guardar(marca);
    }

    // Actualizar una marca
    @PutMapping("/{id}")
    public ResponseEntity<Marca> actualizarMarca(@PathVariable Long id, @RequestBody Marca marcaDetails) {
        return marcaService.buscarPorId(id).map(marca -> {
            marca.setNombre(marcaDetails.getNombre());
            return ResponseEntity.ok(marcaService.guardar(marca));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Eliminar marca
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMarca(@PathVariable Long id) {
        if (marcaService.buscarPorId(id).isPresent()) {
            marcaService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
