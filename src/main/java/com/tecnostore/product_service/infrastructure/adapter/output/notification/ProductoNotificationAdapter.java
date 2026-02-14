package com.tecnostore.product_service.infrastructure.adapter.output.notification;

import com.tecnostore.product_service.application.port.output.ProductoNotificationPort;
import com.tecnostore.product_service.domain.model.Producto;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

/**
 * 🎯 ADAPTADOR DE NOTIFICACIONES (Implementación por defecto)
 *
 * Por ahora solo loguea, después podría enviar emails, Kafka, etc.
 */
@Slf4j
public class ProductoNotificationAdapter implements ProductoNotificationPort {

    @Override
    public void notifyStockBajo(Producto producto, int stockActual) {
        log.warn("⚠️ STOCK BAJO - Producto: {}, Stock actual: {}",
                producto.getNombre(), stockActual);
        // Aquí podría enviar un email, mensaje a Kafka, etc.
    }

    @Override
    public void notifyProductoCreado(Producto producto) {
        log.info("✅ Producto creado: {} - ID: {}",
                producto.getNombre(), producto.getId());
    }

    @Override
    public void notifyPrecioActualizado(Producto producto, BigDecimal precioAnterior) {
        log.info("💰 Precio actualizado - Producto: {}, Precio anterior: {}, Nuevo precio: {}",
                producto.getNombre(), precioAnterior, producto.getPrecio());
    }
}