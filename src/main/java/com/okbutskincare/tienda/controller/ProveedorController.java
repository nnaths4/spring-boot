package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/proveedores")
// ruta base para todos los endpoints de la clase
public class ProveedorController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private ProveedorService proveedorService;

    // Crear proveedor
    @PostMapping
    public ResponseEntity<Proveedor> crearProveedor(@RequestBody Proveedor proveedor) {
        Proveedor creado = proveedorService.guardar(proveedor);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Proveedor>> listarTodos() {
        return ResponseEntity.ok(proveedorService.listarTodos());
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Proveedor> obtenerPorId(@PathVariable Long id) {
        Optional<Proveedor> proveedor = proveedorService.buscarPorId(id);
        return proveedor.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Proveedor> actualizarProveedor(@PathVariable Long id, @RequestBody Proveedor proveedor) {
        Optional<Proveedor> existente = proveedorService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        proveedor.setIdProveedor(id);
        Proveedor actualizado = proveedorService.guardar(proveedor);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProveedor(@PathVariable Long id) {
        Optional<Proveedor> existente = proveedorService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        proveedorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados

    @GetMapping("/buscar/nombre")
    public ResponseEntity<Proveedor> buscarPorNombre(@RequestParam("nombre") String nombre) {
        Optional<Proveedor> proveedor = proveedorService.buscarPorNombre(nombre);
        return proveedor.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/nombre-contiene")
    public ResponseEntity<List<Proveedor>> buscarPorNombreContiene(@RequestParam("keyword") String keyword) {
        return ResponseEntity.ok(proveedorService.buscarPorNombreContiene(keyword));
    }

    @GetMapping("/buscar/email")
    public ResponseEntity<Proveedor> buscarPorEmail(@RequestParam("email") String email) {
        Optional<Proveedor> proveedor = proveedorService.buscarPorEmail(email);
        return proveedor.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/web")
    public ResponseEntity<Proveedor> buscarPorWeb(@RequestParam("web") String web) {
        Optional<Proveedor> proveedor = proveedorService.buscarPorWeb(web);
        return proveedor.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
