package com.tecnostore.product_service.infrastructure.adapter.input.rest.mapper;

import com.tecnostore.product_service.domain.model.Producto;
import com.tecnostore.product_service.infrastructure.adapter.input.rest.dto.ProductoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * 🎯 MAPPER REST: Convierte Dominio → DTOs de respuesta
 *
 * MapStruct genera la implementación
 * Solo necesitamos la interfaz
 */
@Mapper(componentModel = "spring")
public interface ProductoRestMapper {

    // Producto (dominio) → ProductoResponse (DTO)
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "precio", source = "precio")
    ProductoResponse toResponse(Producto producto);

    // Lista de Productos → Lista de Responses
    List<ProductoResponse> toResponseList(List<Producto> productos);

//    // Si necesitamos mapear campos con nombres diferentes
//    @Mapping(target = "id", source = "id")
//    @Mapping(target = "nombre", source = "nombre")
//    @Mapping(target = "precio", source = "precio")
//    @Mapping(target = "stock", source = "stock")
//    @Mapping(target = "createdAt", source = "createdAt")
//    @Mapping(target = "updatedAt", source = "updatedAt")
//    ProductoResponse toResponseWithMapping(Producto producto);
}