package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.ProductoCategoria;
import com.okbutskincare.tienda.model.ProductoCategoriaId;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.ProductoCategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/producto-categoria")
// controlador para manejar solicitudes relacionadas con la relación producto-categoría
public class ProductoCategoriaController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private ProductoCategoriaService productoCategoriaService;

    // Obtener todas las relaciones
    @GetMapping
    public List<ProductoCategoria> listarProductoCategorias() {
        return productoCategoriaService.listarTodas();
    }

    // Buscar relación por IDs de producto y categoría
    @GetMapping("/{idProducto}/{idCategoria}")
    public ResponseEntity<ProductoCategoria> obtenerPorId(
            @PathVariable Long idProducto,
            @PathVariable Long idCategoria) {

        ProductoCategoriaId id = new ProductoCategoriaId(idProducto, idCategoria);
        Optional<ProductoCategoria> relacion = productoCategoriaService.buscarPorId(id);
        return relacion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear nueva relación
    @PostMapping
    public ProductoCategoria crearProductoCategoria(@RequestBody ProductoCategoria productoCategoria) {
        return productoCategoriaService.guardar(productoCategoria);
    }

    // Eliminar relación por IDs de producto y categoría
    @DeleteMapping("/{idProducto}/{idCategoria}")
    public ResponseEntity<Void> eliminarProductoCategoria(
            @PathVariable Long idProducto,
            @PathVariable Long idCategoria) {

        ProductoCategoriaId id = new ProductoCategoriaId(idProducto, idCategoria);
        if (productoCategoriaService.buscarPorId(id).isPresent()) {
            productoCategoriaService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
