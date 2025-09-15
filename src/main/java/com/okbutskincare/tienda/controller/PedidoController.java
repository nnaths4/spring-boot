package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Pedido;
import com.okbutskincare.tienda.model.Cliente;
import com.okbutskincare.tienda.model.MetodoPago;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/pedidos")
// ruta base para todos los endpoints de la clase
public class PedidoController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private PedidoService pedidoService;

    // Crear pedido
    @PostMapping
    public ResponseEntity<Pedido> crearPedido(@RequestBody Pedido pedido) {
        Pedido creado = pedidoService.save(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(pedidoService.findAll());
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {
        Optional<Pedido> pedido = pedidoService.findById(id);
        return pedido.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarPedido(@PathVariable Long id, @RequestBody Pedido pedido) {
        Optional<Pedido> existente = pedidoService.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pedido.setIdPedido(id);
        Pedido actualizado = pedidoService.save(pedido);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        Optional<Pedido> existente = pedidoService.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pedidoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados

    // Buscar pedidos por cliente
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Pedido>> buscarPorCliente(@PathVariable String idCliente) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(idCliente);
        List<Pedido> resultados = pedidoService.findByCliente(cliente);
        return ResponseEntity.ok(resultados);
    }

    // Buscar por método de pago
    @GetMapping("/metodo/{idMetodo}")
    public ResponseEntity<List<Pedido>> buscarPorMetodoPago(@PathVariable Long idMetodo) {
        MetodoPago metodo = new MetodoPago();
        metodo.setIdMetodoPago(idMetodo);
        List<Pedido> resultados = pedidoService.findByMetodoPago(metodo);
        return ResponseEntity.ok(resultados);
    }

    // Buscar por rango de fechas
    @GetMapping("/rango")
    public ResponseEntity<List<Pedido>> buscarPorRangoFechas(@RequestParam("inicio") LocalDate inicio,
                                                             @RequestParam("fin") LocalDate fin) {
        List<Pedido> resultados = pedidoService.findByFechaPedidoBetween(inicio, fin);
        return ResponseEntity.ok(resultados);
    }

    // Buscar pedidos de un cliente entre fechas
    @GetMapping("/cliente/{idCliente}/rango")
    public ResponseEntity<List<Pedido>> buscarPedidosClientePorFechas(@PathVariable String idCliente,
                                                                      @RequestParam("inicio") LocalDate inicio,
                                                                      @RequestParam("fin") LocalDate fin) {
        List<Pedido> resultados = pedidoService.buscarPedidosClientePorFechas(idCliente, inicio, fin);
        return ResponseEntity.ok(resultados);
    }
}