package com.tecnostore.product_service.application.port.output;


import com.tecnostore.product_service.domain.model.Producto;

import java.math.BigDecimal;

/**
 * 🎯 PUERTO DE SALIDA: Para notificaciones (futuro)
 *
 * El dominio necesita notificar cuando algo importante ocurre
 * Pero no sabe cómo (email, Kafka, log)
 */
public interface ProductoNotificationPort {

    void notifyStockBajo(Producto producto, int stockActual);

    void notifyProductoCreado(Producto producto);

    void notifyPrecioActualizado(Producto producto, BigDecimal precioAnterior);
}
