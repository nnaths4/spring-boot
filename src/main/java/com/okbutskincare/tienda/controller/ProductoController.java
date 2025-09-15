package com.okbutskincare.tienda.controller;

import com.okbutskincare.tienda.model.Producto;
// importo las entidades que tienen que ver en el controller
import com.okbutskincare.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// para controlar el código HTTP y el body de la respuesta
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@RestController
// indica que la clase es un controller REST y que los métodos devuelven el body directamente
@RequestMapping("/api/productos")
// ruta base para todos los endpoints de la clase
public class ProductoController { // es la clase que contiene los endpoints

    @Autowired
    // para inyectar la implementación directa del service en vez del repositorio
    private ProductoService productoService;

    // Crear producto
    @PostMapping // endpoint POST /api/productos
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) { // se relaciona el JSON del request a producto
        Producto creado = productoService.guardar(producto); // se envia al service y a su vez este al repository
        return ResponseEntity.status(HttpStatus.CREATED).body(creado); // devuelve una respuesta HTTP
    }

    // Listar todos
    @GetMapping // endpoint GET /api/productos
    public ResponseEntity<List<Producto>> listarTodos() { // llama a listarTodos (metodo del service)
        List<Producto> lista = productoService.listarTodos();
        return ResponseEntity.ok(lista); // devuelve HTTP
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) { // toma la porción de URL al metodo
        Optional<Producto> producto = productoService.buscarPorId(id);
        return producto.map(ResponseEntity::ok) // respuesta HTTP si se encuentra
                       .orElseGet(() -> ResponseEntity.notFound().build()); // respuesta 404 si no se encuentra
    }

    // Actualizar
    @PutMapping("/{id}") // metodo PUT /api/productos
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto producto) { // se toma como base producto por Long id
        Optional<Producto> existente = productoService.buscarPorId(id); // primero se verifica que el producto exista
        if (existente.isEmpty()) { // si el producto no existe,
            return ResponseEntity.notFound().build(); // ...error 404
        }
        // asegurar que se actualice el registro correcto
        producto.setIdProducto(id);
        Producto actualizado = productoService.guardar(producto); // si el producto existe, se guarda
        return ResponseEntity.ok(actualizado); // muestra la informacion actualizada
    }

    // Eliminar
    @DeleteMapping("/{id}") // método DELETE /api/productos
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) { // se toma como base producto por Long id
        Optional<Producto> existente = productoService.buscarPorId(id); // se confirma que el producto exista
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build(); // si no, error 303
        }
        productoService.eliminar(id); // se ejecuta eliminar
        return ResponseEntity.noContent().build(); // se da la respuesta
    }

    // Métodos personalizados: aquí se ejecutan los que se habían escrito en el service
    
    // Buscar por nombre (query param que venia del repository)
    @GetMapping("/buscar") // al final, quedaria método GET /api/productos/buscar?nombre=algo
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam("nombre") String nombre) { // se busca por el atributo nombre con tipo string
        List<Producto> resultados = productoService.buscarPorNombre(nombre); // se ejecuta el metodo buscarPorNombre del service
        return ResponseEntity.ok(resultados); // se muestran los resultados
    }

    // Buscar por marca (ruta /api/productos/marca/{idMarca})
    @GetMapping("/marca/{idMarca}")
    public ResponseEntity<List<Producto>> buscarPorMarca(@PathVariable Long idMarca) {
        List<Producto> resultados = productoService.buscarPorMarca(idMarca);
        return ResponseEntity.ok(resultados);
    }

    // Buscar por categoría (ruta /api/productos/categoria/{idCategoria})
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<Producto>> buscarPorCategoria(@PathVariable Long idCategoria) {
        List<Producto> resultados = productoService.buscarPorCategoria(idCategoria);
        return ResponseEntity.ok(resultados);
    }
}
