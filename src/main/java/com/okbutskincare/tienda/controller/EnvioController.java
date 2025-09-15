package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Envio;
import com.okbutskincare.tienda.model.Pedido;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.EnvioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/envios")
// ruta base para todos los endpoints de la clase
public class EnvioController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private EnvioService envioService;

    // Crear envío
    @PostMapping
    public ResponseEntity<Envio> crearEnvio(@RequestBody Envio envio) {
        Envio creado = envioService.guardar(envio);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Envio>> listarTodos() {
        return ResponseEntity.ok(envioService.listarTodos());
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Envio> obtenerPorId(@PathVariable Long id) {
        Optional<Envio> envio = envioService.buscarPorId(id);
        return envio.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Envio> actualizarEnvio(@PathVariable Long id, @RequestBody Envio envio) {
        Optional<Envio> existente = envioService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        envio.setIdEnvio(id);
        Envio actualizado = envioService.guardar(envio);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEnvio(@PathVariable Long id) {
        Optional<Envio> existente = envioService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        envioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<Envio> buscarPorPedido(@PathVariable Long idPedido) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(idPedido);
        Optional<Envio> envio = envioService.buscarPorPedido(pedido);
        return envio.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/transportadora/{nombre}")
    public ResponseEntity<List<Envio>> buscarPorTransportadora(@PathVariable String nombre) {
        return ResponseEntity.ok(envioService.buscarPorTransportadora(nombre));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Envio>> buscarPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(envioService.buscarPorEstado(estado));
    }
}

