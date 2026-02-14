package com.tecnostore.product_service.application.service;


import com.tecnostore.product_service.application.port.output.ProductoNotificationPort;
import com.tecnostore.product_service.domain.model.Producto;
import com.tecnostore.product_service.domain.model.exception.DomainException;
import com.tecnostore.product_service.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 🎯 SERVICIO DE APLICACIÓN: Implementa los casos de uso
 *
 * RESPONSABILIDADES:
 * 1. Orquestar el flujo de trabajo
 * 2. Aplicar transacciones
 * 3. Coordinar múltiples repositorios/puertos
 * 4. NO contiene reglas de negocio (delega al dominio)
 * 5. NO sabe de tecnologías específicas
 */

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService{

    // Dependencias: Solo interfaces (puertos)
    private final ProductoRepository productoRepository;
    private final ProductoNotificationPort notificationPort;


    // ===========================================
    // COMANDOS
    // ===========================================

    @Override
    public Producto crearProducto(String nombre, BigDecimal precio, Integer stockInicial) {
        log.info("Ejecutando caso de uso: crearProducto -nombre: {}, precio: {}, stockInicial: {}", nombre, precio, stockInicial);

        // 1. CREAR: El dominio aplica reglas de negocio
        Producto producto = new Producto(nombre, precio, stockInicial);

        // 2.   PERSISTIR: El repositorio se encarga de guardar el producto
        Producto  productoCreated = productoRepository.save(producto);

        // 3. NOTIFICAR: El puerto de notificación se encarga de enviar la alerta
        notificationPort.notifyProductoCreado(productoCreated);


        return productoCreated;
    }

    @Override
    public Producto actualizarPrecio(String id, BigDecimal nuevoPrecio) {
        log.info("Ejecutando caso de uso: actualizarPrecio -id: {}, nuevoPrecio: {}", id, nuevoPrecio);

        // 1. Buscar: el producto debe existir
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new DomainException("Producto no encontrado: " + id));

        //2.  MODIFICAR: El dominio aplica reglas de negocio
        BigDecimal lastPrice = producto.getPrecio();
        producto.updatePrice(nuevoPrecio);

        // 3. PERSISTIR: El repositorio se encarga de guardar el producto
        Producto productoUpdated = productoRepository.save(producto);

        // 4. NOTIFICAR: El puerto de notificación se encarga de enviar la alerta
        if(lastPrice.compareTo(producto.getPrecio()) > 0){
            notificationPort.notifyPrecioActualizado(productoUpdated, lastPrice);
        }


        return productoUpdated;
    }

    @Override
    public Producto actualizarNombre(String id, String nuevoNombre) {
        log.info("Actualizando nombre - id: {}, nuevo nombre: {}", id, nuevoNombre);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new DomainException("Producto no encontrado: " + id));

        producto.updateName(nuevoNombre);

        return productoRepository.save(producto);
    }

    @Override
    public Producto reducirStock(String id, int cantidad) {
        log.info("Reduciendo stock - id: {}, cantidad: {}", id, cantidad);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new DomainException("Producto no encontrado: " + id));

        // REGLA DE NEGOCIO: Aplicada por el dominio
        producto.reduceStock(cantidad);

        Producto productoActualizado = productoRepository.save(producto);

        // NOTIFICAR STOCK BAJO si es necesario
        if (productoActualizado.getStock() < 5) {  // Umbral configurable
            notificationPort.notifyStockBajo(productoActualizado, productoActualizado.getStock());
        }

        return productoActualizado;
    }

    @Override
    public Producto reponerStock(String id, int cantidad) {
        log.info("Reponiendo stock - id: {}, cantidad: {}", id, cantidad);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new DomainException("Producto no encontrado: " + id));

        producto.reponerStock(cantidad);

        return productoRepository.save(producto);
    }

    @Override
    public void eliminarProducto(String id) {
        log.info("Eliminando producto - id: {}", id);

        if (!productoRepository.existsById(id)) {
            throw new DomainException("Producto no encontrado: " + id);
        }

        productoRepository.deleteById(id);
    }

    // ===========================================
    // CONSULTAS
    // ===========================================

    @Override
    @Transactional(readOnly = true)
    public Optional<Producto> obtenerProducto(String id) {
        return productoRepository.findById(id);
    }

    @Override
    public List<Producto> obtenerTodosProductos() {
        return productoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> buscarPorNombre(String termino) {
        return productoRepository.findByNombreContaining(termino);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> obtenerProductosStockBajo(Integer umbral) {
        return productoRepository.findByStockLessThan(umbral);
    }
}
