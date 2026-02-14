package com.tecnostore.product_service.infrastructure.config;



import com.tecnostore.product_service.application.port.output.ProductoNotificationPort;
import com.tecnostore.product_service.infrastructure.adapter.output.notification.ProductoNotificationAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * 🎯 CONFIGURACIÓN DE BEANS
 *
 * Define los beans que no pueden ser detectados automáticamente
 * o que necesitan configuración especial
 */
@Configuration
public class BeanConfiguration {

    /**
     * Adaptador de notificaciones (implementación por defecto)
     * Más adelante podría ser Kafka, RabbitMQ, etc.
     */
    @Bean
    @Primary
    public ProductoNotificationPort productoNotificationPort() {
        return new ProductoNotificationAdapter();
    }

    // Podríamos tener más beans aquí según necesidades
}