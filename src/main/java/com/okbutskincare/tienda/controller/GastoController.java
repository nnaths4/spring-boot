package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Gasto;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.GastoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/gastos")
// ruta base para todos los endpoints de la clase
public class GastoController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private GastoService gastoService;

    // Listar todos los gastos
    @GetMapping
    public ResponseEntity<List<Gasto>> listarTodos() {
        return ResponseEntity.ok(gastoService.listarTodos());
    }

    // Obtener gasto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Gasto> obtenerPorId(@PathVariable Long id) {
        return gastoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear gasto
    @PostMapping
    public ResponseEntity<Gasto> crearGasto(@RequestBody Gasto gasto) {
        Gasto nuevo = gastoService.guardar(gasto);
        return ResponseEntity.status(201).body(nuevo);
    }

    // Actualizar gasto
    @PutMapping("/{id}")
    public ResponseEntity<Gasto> actualizarGasto(@PathVariable Long id, @RequestBody Gasto gasto) {
        if (gastoService.buscarPorId(id).isPresent()) {
            gasto.setIdGasto(id);
            return ResponseEntity.ok(gastoService.guardar(gasto));
        }
        return ResponseEntity.notFound().build();
    }

    // Eliminar gasto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarGasto(@PathVariable Long id) {
        if (gastoService.buscarPorId(id).isPresent()) {
            gastoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Buscar por categoría
    @GetMapping("/buscar/categoria/{categoria}")
    public ResponseEntity<List<Gasto>> buscarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(gastoService.buscarPorCategoria(categoria));
    }

    // Buscar por fechas
    @GetMapping("/buscar/fechas")
    public ResponseEntity<List<Gasto>> buscarPorFechas(@RequestParam LocalDate inicio,
                                                       @RequestParam LocalDate fin) {
        return ResponseEntity.ok(gastoService.buscarPorFechas(inicio, fin));
    }

    // Buscar por monto mayor a X
    @GetMapping("/buscar/monto-mayor/{monto}")
    public ResponseEntity<List<Gasto>> buscarPorMontoMayor(@PathVariable BigDecimal monto) {
        return ResponseEntity.ok(gastoService.buscarPorMontoMayor(monto));
    }

    // Calcular total por categoría y fechas
    @GetMapping("/total/categoria-fechas")
    public ResponseEntity<BigDecimal> calcularTotalPorCategoriaYFechas(@RequestParam String categoria,
                                                                       @RequestParam LocalDate inicio,
                                                                       @RequestParam LocalDate fin) {
        return ResponseEntity.ok(gastoService.calcularTotalPorCategoriaYFechas(categoria, inicio, fin));
    }
}
