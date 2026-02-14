package com.tecnostore.product_service.infrastructure.adapter.input.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * 🎯 DTO DE ENTRADA: Lo que el cliente envía en la petición
 *
 * CARACTERÍSTICAS:
 * - Record de Java (inmutable)
 * - Validaciones con Jakarta Validation
 * - Documentación con Swagger
 */
@Schema(description = "Datos para crear/actualizar un producto")
public record ProductoRequest(

        @Schema(description = "Nombre del producto", example = "iPhone 15")
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
        String nombre,

        @Schema(description = "Precio del producto", example = "999.99")
        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor que cero")
        @Digits(integer = 8, fraction = 2, message = "Formato de precio inválido")
        BigDecimal precio,

        @Schema(description = "Stock inicial", example = "10")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock

) {}
