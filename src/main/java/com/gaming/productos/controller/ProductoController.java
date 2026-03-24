package com.gaming.productos.controller;

import com.gaming.productos.model.Producto;
import com.gaming.productos.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller - VERSION SIMPLE.
 * API REST basica con CRUD completo.
 * Sin validaciones complejas ni manejo de errores avanzado.
 *
 * Autor: Prof. Sting Parra Silva
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // GET /api/productos - Obtener todos
    @GetMapping
    public List<Producto> obtenerTodos() {
        return service.obtenerTodos();
    }

    // GET /api/productos/1 - Obtener por ID
    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // POST /api/productos - Crear nuevo
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return service.crear(producto);
    }

    // PUT /api/productos/1 - Actualizar
    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return service.actualizar(id, producto);
    }

    // DELETE /api/productos/1 - Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
