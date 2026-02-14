package com.tecnostore.product_service.infrastructure.adapter.input.rest;


import com.tecnostore.product_service.application.service.ProductoService;
import com.tecnostore.product_service.domain.model.Producto;
import com.tecnostore.product_service.infrastructure.adapter.input.rest.dto.ProductoRequest;
import com.tecnostore.product_service.infrastructure.adapter.input.rest.dto.ProductoResponse;
import com.tecnostore.product_service.infrastructure.adapter.input.rest.mapper.ProductoRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 🎯 CONTROLADOR REST: Punto de entrada HTTP
 *
 * RESPONSABILIDADES:
 * 1. Recibir peticiones HTTP
 * 2. Validar datos de entrada
 * 3. Convertir DTOs a objetos de dominio
 * 4. Llamar al servicio de aplicación
 * 5. Convertir resultados a DTOs de respuesta
 * 6. Devolver respuestas HTTP
 */

@Slf4j
@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
@Tag(name="ProductoController", description="Controlador REST para gestionar productos")
public class ProductoController {

    private final ProductoService productoService; // Servicio de aplicación
    private final ProductoRestMapper mapper; // Mapper para convertir entre DTOs y objetos de dominio


    // ===========================================
    // POST /api/productos - Crear producto
    // ===========================================
    @PostMapping
    @Operation(summary = "Crear un nuevo producto")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno")
    })
    public ResponseEntity<ProductoResponse> crearProducto(
            @Valid @RequestBody ProductoRequest request) {

        log.info("POST /productos - Creando producto: {}", request.nombre());

        // 1. Llamar al caso de uso (servicio de aplicación)
        Producto productoCreado = productoService.crearProducto(
                request.nombre(),
                request.precio(),
                request.stock()
        );

        // 2. Convertir a DTO de respuesta
        ProductoResponse response = mapper.toResponse(productoCreado);

        // 3. Retornar 201 Created
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ===========================================
    // GET /api/productos/{id} - Obtener por ID
    // ===========================================

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un producto por su ID")
    public ResponseEntity<ProductoResponse> obtenerProducto(
            @Parameter(description = "ID del producto", required = true)
            @PathVariable String id) {

        log.info("GET /productos/{}", id);

        return productoService.obtenerProducto(id)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ===========================================
    // GET /api/productos - Listar todos
    // ===========================================

    @GetMapping
    @Operation(summary = "Obtener todos los productos")
    public ResponseEntity<List<ProductoResponse>> obtenerTodos() {

        List<Producto> productos = productoService.obtenerTodosProductos();
        return ResponseEntity.ok(mapper.toResponseList(productos));
    }

    // ===========================================
    // PATCH /api/productos/{id}/precio
    // ===========================================

    @PatchMapping("/{id}/precio")
    @Operation(summary = "Actualizar el precio de un producto")
    public ResponseEntity<ProductoResponse> actualizarPrecio(
            @PathVariable String id,
            @RequestBody BigDecimal nuevoPrecio) {

        Producto producto = productoService.actualizarPrecio(id, nuevoPrecio);
        return ResponseEntity.ok(mapper.toResponse(producto));
    }

    // ===========================================
    // PATCH /api/productos/{id}/stock/reducir
    // ===========================================

    @PatchMapping("/{id}/stock/reducir")
    @Operation(summary = "Reducir stock de un producto (por venta)")
    public ResponseEntity<ProductoResponse> reducirStock(
            @PathVariable String id,
            @RequestParam int cantidad) {

        Producto producto = productoService.reducirStock(id, cantidad);
        return ResponseEntity.ok(mapper.toResponse(producto));
    }

    // ===========================================
    // PATCH /api/productos/{id}/stock/reponer
    // ===========================================

    @PatchMapping("/{id}/stock/reponer")
    @Operation(summary = "Reponer stock de un producto")
    public ResponseEntity<ProductoResponse> reponerStock(
            @PathVariable String id,
            @RequestParam int cantidad) {

        Producto producto = productoService.reponerStock(id, cantidad);
        return ResponseEntity.ok(mapper.toResponse(producto));
    }

    // ===========================================
    // PUT /api/productos/{id} - Actualización completa
    // ===========================================

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto completo")
    public ResponseEntity<ProductoResponse> actualizarProducto(
            @PathVariable String id,
            @Valid @RequestBody ProductoRequest request) {

        // Primero actualizamos nombre y precio
        Producto producto = productoService.actualizarNombre(id, request.nombre());
        producto = productoService.actualizarPrecio(id, request.precio());

        // Luego ajustamos stock si es necesario (simplificado)
        // En un caso real habría lógica más compleja

        return ResponseEntity.ok(mapper.toResponse(producto));
    }

    // ===========================================
    // DELETE /api/productos/{id}
    // ===========================================

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto")
    public ResponseEntity<Void> eliminarProducto(@PathVariable String id) {

        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    // ===========================================
    // GET /api/productos/buscar - Búsquedas
    // ===========================================

    @GetMapping("/buscar")
    @Operation(summary = "Buscar productos por nombre")
    public ResponseEntity<List<ProductoResponse>> buscarPorNombre(
            @RequestParam String q) {

        List<Producto> productos = productoService.buscarPorNombre(q);
        return ResponseEntity.ok(mapper.toResponseList(productos));
    }

    @GetMapping("/stock-bajo")
    @Operation(summary = "Obtener productos con stock bajo")
    public ResponseEntity<List<ProductoResponse>> stockBajo(
            @RequestParam(defaultValue = "5") Integer umbral) {

        List<Producto> productos = productoService.obtenerProductosStockBajo(umbral);
        return ResponseEntity.ok(mapper.toResponseList(productos));
    }



}
