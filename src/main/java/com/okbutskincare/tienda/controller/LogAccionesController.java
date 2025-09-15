package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.LogAcciones;
import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.LogAccionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/logs")
// ruta base para todos los endpoints de la clase
public class LogAccionesController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private LogAccionesService logService;

    // Listar todos los logs
    @GetMapping
    public ResponseEntity<List<LogAcciones>> listarTodos() {
        return ResponseEntity.ok(logService.listarTodos());
    }

    // Obtener log por ID
    @GetMapping("/{id}")
    public ResponseEntity<LogAcciones> obtenerPorId(@PathVariable Long id) {
        return logService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear log
    @PostMapping
    public ResponseEntity<LogAcciones> crearLog(@RequestBody LogAcciones log) {
        LogAcciones nuevo = logService.guardar(log);
        return ResponseEntity.status(201).body(nuevo);
    }

    // Eliminar log
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLog(@PathVariable Long id) {
        if (logService.buscarPorId(id).isPresent()) {
            logService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Buscar por empleado
    @PostMapping("/buscar/empleado")
    public ResponseEntity<List<LogAcciones>> buscarPorEmpleado(@RequestBody Empleado empleado) {
        return ResponseEntity.ok(logService.buscarPorEmpleado(empleado));
    }

    // Buscar logs por rango de fechas
    @GetMapping("/buscar/fechas")
    public ResponseEntity<List<LogAcciones>> buscarPorFechas(@RequestParam LocalDateTime inicio,
                                                             @RequestParam LocalDateTime fin) {
        return ResponseEntity.ok(logService.buscarPorFechas(inicio, fin));
    }

    // Buscar logs por empleado y fechas
    @GetMapping("/buscar/empleado-fechas")
    public ResponseEntity<List<LogAcciones>> buscarPorEmpleadoYFechas(@RequestParam Long idEmpleado,
                                                                      @RequestParam LocalDateTime inicio,
                                                                      @RequestParam LocalDateTime fin) {
        return ResponseEntity.ok(logService.buscarPorEmpleadoYFechas(idEmpleado, inicio, fin));
    }

    // Buscar logs por acción
    @GetMapping("/buscar/accion/{keyword}")
    public ResponseEntity<List<LogAcciones>> buscarPorAccion(@PathVariable String keyword) {
        return ResponseEntity.ok(logService.buscarPorAccion(keyword));
    }
}
