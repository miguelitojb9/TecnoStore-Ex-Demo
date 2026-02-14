package com.tecnostore.product_service.infrastructure.adapter.input.rest.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 🎯 DTO DE ERROR: Respuesta estandarizada para errores
 */
@Data
@Builder
@Schema(description = "Estructura de error estandarizada")
public class ErrorResponse {

    @Schema(description = "Código de error", example = "PRODUCTO_NOT_FOUND")
    private String code;

    @Schema(description = "Mensaje descriptivo", example = "Producto no encontrado con id: 123")
    private String message;

    @Schema(description = "Código HTTP", example = "404")
    private int status;

    @Schema(description = "Timestamp del error", example = "2024-01-15T10:30:00")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    @Schema(description = "Errores de validación (si aplica)")
    private List<String> errors;

    @Schema(description = "Path donde ocurrió el error", example = "/api/productos/123")
    private String path;
}