package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.PedidoDetalle;
import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.PedidoDetalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/pedidos-detalle")
// ruta base para todos los endpoints de la clase
public class PedidoDetalleController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private PedidoDetalleService pedidoDetalleService;

    // Crear detalle
    @PostMapping
    public ResponseEntity<PedidoDetalle> crearPedidoDetalle(@RequestBody PedidoDetalle pedidoDetalle) {
        PedidoDetalle creado = pedidoDetalleService.save(pedidoDetalle);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<PedidoDetalle>> listarTodos() {
        return ResponseEntity.ok(pedidoDetalleService.findAll());
    }

    // Obtener por ID compuesto
    @GetMapping("/{idPedido}/{idProducto}")
    public ResponseEntity<PedidoDetalle> obtenerPorId(@PathVariable Long idPedido, @PathVariable Long idProducto) {
        Optional<PedidoDetalle> detalle = pedidoDetalleService.findById(idPedido, idProducto);
        return detalle.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{idPedido}/{idProducto}")
    public ResponseEntity<PedidoDetalle> actualizarPedidoDetalle(@PathVariable Long idPedido,
                                                                 @PathVariable Long idProducto,
                                                                 @RequestBody PedidoDetalle pedidoDetalle) {
        Optional<PedidoDetalle> existente = pedidoDetalleService.findById(idPedido, idProducto);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pedidoDetalle.setId(new com.okbutskincare.tienda.model.PedidoDetalleId(idPedido, idProducto));
        PedidoDetalle actualizado = pedidoDetalleService.save(pedidoDetalle);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar
    @DeleteMapping("/{idPedido}/{idProducto}")
    public ResponseEntity<Void> eliminarPedidoDetalle(@PathVariable Long idPedido, @PathVariable Long idProducto) {
        Optional<PedidoDetalle> existente = pedidoDetalleService.findById(idPedido, idProducto);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pedidoDetalleService.deleteById(idPedido, idProducto);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<PedidoDetalle>> buscarPorPedido(@PathVariable Long idPedido) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(idPedido);
        return ResponseEntity.ok(pedidoDetalleService.findByPedido(pedido));
    }

    @GetMapping("/producto/{idProducto}")
    public ResponseEntity<List<PedidoDetalle>> buscarPorProducto(@PathVariable Long idProducto) {
        Producto producto = new Producto();
        producto.setIdProducto(idProducto);
        return ResponseEntity.ok(pedidoDetalleService.findByProducto(producto));
    }
}
