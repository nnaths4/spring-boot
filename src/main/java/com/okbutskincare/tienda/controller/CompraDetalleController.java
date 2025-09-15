package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.CompraDetalle;
import com.okbutskincare.tienda.model.CompraDetalleId;
import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.CompraDetalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/compras-detalle")
// ruta base para todos los endpoints de la clase
public class CompraDetalleController {

    @Autowired
     // para inyectar la implementación directa del service en vez del repositorio
    private CompraDetalleService compraDetalleService;

    // Crear detalle de compra
    @PostMapping
    public ResponseEntity<CompraDetalle> crearCompraDetalle(@RequestBody CompraDetalle compraDetalle) {
        CompraDetalle creado = compraDetalleService.guardar(compraDetalle);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<CompraDetalle>> listarTodos() {
        return ResponseEntity.ok(compraDetalleService.listarTodos());
    }

    // Obtener por ID compuesto
    @GetMapping("/{idCompra}/{idProducto}")
    public ResponseEntity<CompraDetalle> obtenerPorId(@PathVariable Long idCompra, @PathVariable Long idProducto) {
        CompraDetalleId id = new CompraDetalleId(idCompra, idProducto);
        Optional<CompraDetalle> detalle = compraDetalleService.buscarPorId(id);
        return detalle.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{idCompra}/{idProducto}")
    public ResponseEntity<CompraDetalle> actualizarCompraDetalle(@PathVariable Long idCompra,
                                                                 @PathVariable Long idProducto,
                                                                 @RequestBody CompraDetalle compraDetalle) {
        CompraDetalleId id = new CompraDetalleId(idCompra, idProducto);
        Optional<CompraDetalle> existente = compraDetalleService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        compraDetalle.setId(id);
        CompraDetalle actualizado = compraDetalleService.guardar(compraDetalle);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar
    @DeleteMapping("/{idCompra}/{idProducto}")
    public ResponseEntity<Void> eliminarCompraDetalle(@PathVariable Long idCompra, @PathVariable Long idProducto) {
        CompraDetalleId id = new CompraDetalleId(idCompra, idProducto);
        Optional<CompraDetalle> existente = compraDetalleService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        compraDetalleService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados

    @GetMapping("/compra/{idCompra}")
    public ResponseEntity<List<CompraDetalle>> buscarPorCompra(@PathVariable Long idCompra) {
        Compra compra = new Compra();
        compra.setIdCompra(idCompra);
        return ResponseEntity.ok(compraDetalleService.buscarPorCompra(compra));
    }

    @GetMapping("/producto/{idProducto}")
    public ResponseEntity<List<CompraDetalle>> buscarPorProducto(@PathVariable Long idProducto) {
        Producto producto = new Producto();
        producto.setIdProducto(idProducto);
        return ResponseEntity.ok(compraDetalleService.buscarPorProducto(producto));
    }

    @GetMapping("/cantidad-mayor/{cantidad}")
    public ResponseEntity<List<CompraDetalle>> buscarPorCantidadMayor(@PathVariable int cantidad) {
        return ResponseEntity.ok(compraDetalleService.buscarPorCantidadMayor(cantidad));
    }
}
