package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Cliente;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/clientes")
// ruta base para todos los endpoints de la clase
public class ClienteController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private ClienteService clienteService;

    // Crear cliente
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente) {
        Cliente creado = clienteService.guardar(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Cliente>> listarTodos() {
        List<Cliente> lista = clienteService.obtenerTodos();
        return ResponseEntity.ok(lista);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable String id) {
        Optional<Cliente> cliente = clienteService.obtenerPorId(id);
        return cliente.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar cliente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable String id, @RequestBody Cliente cliente) {
        Optional<Cliente> existente = clienteService.obtenerPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        cliente.setIdCliente(id); // asegurar que se actualice el correcto
        Cliente actualizado = clienteService.guardar(cliente);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable String id) {
        Optional<Cliente> existente = clienteService.obtenerPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Buscar por email
    @GetMapping("/buscar/email")
    public ResponseEntity<Cliente> buscarPorEmail(@RequestParam("email") String email) {
        Optional<Cliente> resultado = clienteService.buscarPorEmail(email);
        return resultado.map(ResponseEntity::ok)
                        .orElseGet(() -> ResponseEntity.notFound().build());
    }

   // Buscar por ciudad
    @GetMapping("/buscar/ciudad")
    public ResponseEntity<List<Cliente>> buscarPorCiudad(@RequestParam("ciudad") String ciudad) {
        List<Cliente> resultados = clienteService.buscarPorCiudad(ciudad);
        return ResponseEntity.ok(resultados);
    }

    // Buscar por departamento
    @GetMapping("/buscar/departamento")
    public ResponseEntity<List<Cliente>> buscarPorDepartamento(@RequestParam("departamento") String departamento) {
        List<Cliente> resultados = clienteService.buscarPorDepartamento(departamento);
        return ResponseEntity.ok(resultados);
    }

    // Buscar por nombre (palabra clave)
    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<Cliente>> buscarPorNombre(@RequestParam("keyword") String keyword) {
        List<Cliente> resultados = clienteService.buscarPorNombre(keyword);
        return ResponseEntity.ok(resultados);
    }
}