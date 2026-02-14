package com.tecnostore.product_service.infrastructure.adapter.input.rest.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * 🎯 DTO DE SALIDA: Lo que el cliente recibe como respuesta
 *
 * No exponemos el objeto de dominio directamente
 * Controlamos qué campos se envían
 */
@Schema(description = "Respuesta con datos del producto")
public record ProductoResponse(

        @Schema(description = "ID único del producto", example = "123e4567-e89b-12d3-a456-426614174000")
        String id,

        @Schema(description = "Nombre del producto", example = "iPhone 15")
        String nombre,

        @Schema(description = "Precio del producto", example = "999.99")
        BigDecimal precio,

        @Schema(description = "Stock disponible", example = "10")
        Integer stock,

        @Schema(description = "Fecha de creación", example = "2024-01-15T10:30:00Z")
        Instant createdAt,

        @Schema(description = "Fecha de última actualización", example = "2024-01-15T10:30:00Z")
        Instant updatedAt

) {}