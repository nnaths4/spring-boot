package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Categoria;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/categorias")
// ruta base para todos los endpoints de la clase
public class CategoriaController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private CategoriaService categoriaService;

    // Obtener todas las categorías
    @GetMapping
    public List<Categoria> listarCategorias() {
        return categoriaService.listarTodas();
    }

    // Buscar categoría por ID
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerPorId(@PathVariable Long id) {
        Optional<Categoria> categoria = categoriaService.buscarPorId(id);
        return categoria.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Buscar categoría por nombre
    @GetMapping("/buscar")
    public ResponseEntity<Categoria> obtenerPorNombre(@RequestParam String nombre) {
        Optional<Categoria> categoria = categoriaService.buscarPorNombre(nombre);
        return categoria.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear una nueva categoría
    @PostMapping
    public Categoria crearCategoria(@RequestBody Categoria categoria) {
        return categoriaService.guardar(categoria);
    }

    // Actualizar una categoría
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizarCategoria(@PathVariable Long id, @RequestBody Categoria categoriaDetails) {
        return categoriaService.buscarPorId(id).map(categoria -> {
            categoria.setNombre(categoriaDetails.getNombre());
            return ResponseEntity.ok(categoriaService.guardar(categoria));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Eliminar categoría
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
        if (categoriaService.buscarPorId(id).isPresent()) {
            categoriaService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
