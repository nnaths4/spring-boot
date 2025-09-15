package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Compra;
import com.okbutskincare.tienda.model.Proveedor;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/compras")
// ruta base para todos los endpoints de la clase
public class CompraController {

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private CompraService compraService;

    // Crear compra
    @PostMapping
    public ResponseEntity<Compra> crearCompra(@RequestBody Compra compra) {
        Compra creada = compraService.guardar(compra);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // Listar todas
    @GetMapping
    public ResponseEntity<List<Compra>> listarTodas() {
        return ResponseEntity.ok(compraService.listarTodas());
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Compra> obtenerPorId(@PathVariable Long id) {
        Optional<Compra> compra = compraService.buscarPorId(id);
        return compra.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Compra> actualizarCompra(@PathVariable Long id, @RequestBody Compra compra) {
        Optional<Compra> existente = compraService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        compra.setIdCompra(id);
        Compra actualizada = compraService.guardar(compra);
        return ResponseEntity.ok(actualizada);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCompra(@PathVariable Long id) {
        Optional<Compra> existente = compraService.buscarPorId(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        compraService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Métodos personalizados

    // Buscar compras por proveedor
    @GetMapping("/proveedor/{idProveedor}")
    public ResponseEntity<List<Compra>> buscarPorProveedor(@PathVariable Long idProveedor) {
        Proveedor proveedor = new Proveedor();
        proveedor.setIdProveedor(idProveedor);
        return ResponseEntity.ok(compraService.buscarPorProveedor(proveedor));
    }

    // Buscar compras entre fechas
    @GetMapping("/rango")
    public ResponseEntity<List<Compra>> buscarPorRangoFechas(@RequestParam("inicio") LocalDate inicio,
                                                             @RequestParam("fin") LocalDate fin) {
        return ResponseEntity.ok(compraService.buscarPorRangoFechas(inicio, fin));
    }

    // Buscar compras con costo mayor a X
    @GetMapping("/costo-mayor")
    public ResponseEntity<List<Compra>> buscarPorCostoMayor(@RequestParam("monto") BigDecimal monto) {
        return ResponseEntity.ok(compraService.buscarPorCostoMayor(monto));
    }

    // Buscar compras de un proveedor entre fechas
    @GetMapping("/proveedor/{idProveedor}/rango")
    public ResponseEntity<List<Compra>> buscarPorProveedorYFechas(@PathVariable Long idProveedor,
                                                                  @RequestParam("inicio") LocalDate inicio,
                                                                  @RequestParam("fin") LocalDate fin) {
        return ResponseEntity.ok(compraService.buscarPorProveedorYFechas(idProveedor, inicio, fin));
    }
}
