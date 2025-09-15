package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/empleados")
// ruta base para todos los endpoints de la clase
public class EmpleadoController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private EmpleadoService empleadoService;

    // Listar todos los empleados
    @GetMapping
    public ResponseEntity<List<Empleado>> listarTodos() {
        return ResponseEntity.ok(empleadoService.listarTodos());
    }

    // Obtener empleado por ID
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id) {
        return empleadoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nuevo empleado
    @PostMapping
    public ResponseEntity<Empleado> crearEmpleado(@RequestBody Empleado empleado) {
        Empleado nuevo = empleadoService.guardar(empleado);
        return ResponseEntity.status(201).body(nuevo);
    }

    // Actualizar empleado
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Long id, @RequestBody Empleado empleado) {
        if (empleadoService.buscarPorId(id).isPresent()) {
            empleado.setIdEmpleado(id);
            return ResponseEntity.ok(empleadoService.guardar(empleado));
        }
        return ResponseEntity.notFound().build();
    }

    // Eliminar empleado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id) {
        if (empleadoService.buscarPorId(id).isPresent()) {
            empleadoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Buscar por email
    @GetMapping("/buscar/email/{email}")
    public ResponseEntity<Empleado> buscarPorEmail(@PathVariable String email) {
        return empleadoService.buscarPorEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Verificar si existe por email
    @GetMapping("/existe/email/{email}")
    public ResponseEntity<Boolean> existePorEmail(@PathVariable String email) {
        return ResponseEntity.ok(empleadoService.existePorEmail(email));
    }

    // Buscar empleados por rol
    @GetMapping("/buscar/rol/{rol}")
    public ResponseEntity<List<Empleado>> buscarPorRol(@PathVariable String rol) {
        return ResponseEntity.ok(empleadoService.buscarPorRol(rol));
    }

    // Buscar empleados por nombre
    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<List<Empleado>> buscarPorNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(empleadoService.buscarPorNombre(nombre));
    }
}
