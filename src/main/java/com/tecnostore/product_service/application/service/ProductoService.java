package com.tecnostore.product_service.application.service;


import com.tecnostore.product_service.domain.model.Producto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 🎯 PUERTO DE ENTRADA: Define las operaciones que ofrece mi aplicación
 *
 * - Es la "interfaz pública" de mi microservicio
 * - Define casos de uso en lenguaje de dominio
 * - Quien implemente esto será el "cerebro" de la app
 */
public interface ProductoService {
    // ===========================================
    // COMANDOS (operaciones de escritura)
    // ===========================================

    /**
     * Caso de uso: Crear un nuevo producto
     */
    Producto crearProducto(String nombre, BigDecimal precio, Integer stockInicial);

    /**
     * Caso de uso: Actualizar precio de un producto
     */
    Producto actualizarPrecio(String id, BigDecimal nuevoPrecio);

    /**
     * Caso de uso: Actualizar nombre de un producto
     */
    Producto actualizarNombre(String id, String nuevoNombre);

    /**
     * Caso de uso: Reducir stock (por venta)
     */
    Producto reducirStock(String id, int cantidad);

    /**
     * Caso de uso: Reponer stock (por compra)
     */
    Producto reponerStock(String id, int cantidad);

    /**
     * Caso de uso: Eliminar producto
     */
    void eliminarProducto(String id);

    // ===========================================
    // CONSULTAS (operaciones de lectura)
    // ===========================================

    /**
     * Caso de uso: Buscar producto por ID
     */
    Optional<Producto> obtenerProducto(String id);

    /**
     * Caso de uso: Listar todos los productos
     */
    List<Producto> obtenerTodosProductos();

    /**
     * Caso de uso: Buscar productos por nombre
     */
    List<Producto> buscarPorNombre(String termino);

    /**
     * Caso de uso: Productos con stock bajo
     */
    List<Producto> obtenerProductosStockBajo(Integer umbral);
}
