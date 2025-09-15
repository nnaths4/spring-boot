package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.CarritoDetalle;
import com.okbutskincare.tienda.model.CarritoDetalleId;
import com.okbutskincare.tienda.model.Carrito;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.CarritoDetalleService;
import com.okbutskincare.tienda.service.CarritoService;
import com.okbutskincare.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/carrito-detalles")
// ruta base para todos los endpoints de la clase
public class CarritoDetalleController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private CarritoDetalleService carritoDetalleService;

    @Autowired
    private CarritoService carritoService;

    @Autowired
    private ProductoService productoService;

    // Crear detalle
    @PostMapping
    public ResponseEntity<CarritoDetalle> crearCarritoDetalle(@RequestBody CarritoDetalle detalle) {
        CarritoDetalle creado = carritoDetalleService.save(detalle);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<CarritoDetalle>> listarTodos() {
        List<CarritoDetalle> lista = carritoDetalleService.findAll();
        return ResponseEntity.ok(lista);
    }

    // Obtener por ID compuesto
    @GetMapping("/{idCarrito}/{idProducto}")
    public ResponseEntity<CarritoDetalle> obtenerPorId(@PathVariable Long idCarrito, @PathVariable Long idProducto) {
        Optional<CarritoDetalle> detalle = carritoDetalleService.findById(idCarrito, idProducto);
        return detalle.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar detalle
    @PutMapping("/{idCarrito}/{idProducto}")
    public ResponseEntity<CarritoDetalle> actualizarCarritoDetalle(
            @PathVariable Long idCarrito,
            @PathVariable Long idProducto,
            @RequestBody CarritoDetalle detalle) {

        Optional<CarritoDetalle> existente = carritoDetalleService.findById(idCarrito, idProducto);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        detalle.setId(new CarritoDetalleId(idCarrito, idProducto));
        CarritoDetalle actualizado = carritoDetalleService.save(detalle);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar detalle
    @DeleteMapping("/{idCarrito}/{idProducto}")
    public ResponseEntity<Void> eliminarCarritoDetalle(@PathVariable Long idCarrito, @PathVariable Long idProducto) {
        Optional<CarritoDetalle> existente = carritoDetalleService.findById(idCarrito, idProducto);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        carritoDetalleService.deleteById(idCarrito, idProducto);
        return ResponseEntity.noContent().build();
    }

    // Buscar por carrito
    @GetMapping("/buscar/carrito/{idCarrito}")
    public ResponseEntity<List<CarritoDetalle>> buscarPorCarrito(@PathVariable Long idCarrito) {
        Optional<Carrito> carrito = carritoService.obtenerPorId(idCarrito);
        if (carrito.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<CarritoDetalle> resultados = carritoDetalleService.findByCarrito(carrito.get());
        return ResponseEntity.ok(resultados);
    }

    // Buscar por producto
    @GetMapping("/buscar/producto/{idProducto}")
    public ResponseEntity<List<CarritoDetalle>> buscarPorProducto(@PathVariable Long idProducto) {
        Optional<Producto> producto = productoService.buscarPorId(idProducto);
        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<CarritoDetalle> resultados = carritoDetalleService.findByProducto(producto.get());
        return ResponseEntity.ok(resultados);
    }
}
