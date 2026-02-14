package com.tecnostore.product_service.infrastructure.adapter.output.persistence.mapper;


import com.tecnostore.product_service.domain.model.Producto;
import com.tecnostore.product_service.infrastructure.adapter.output.persistence.entity.ProductoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 🎯 MAPPER DE PERSISTENCIA (con MapStruct)
 *
 * Convierte entre DOMINIO (Producto) e INFRAESTRUCTURA (ProductoEntity)
 * MapStruct genera la implementación en tiempo de compilación
 */
@Mapper(componentModel = "spring")
public interface ProductoPersistenceMapper {

    // Dominio → Entidad (para guardar)
    ProductoEntity toEntity(Producto dominio);


    // Entidad → Dominio (usa el constructor completo)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "precio", source = "precio")
    @Mapping(target = "stock", source = "stock")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    Producto toDomain(ProductoEntity entity);

    // Si hay campos con nombres diferentes, se mapean explícitamente
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    ProductoEntity toEntityWithTimestamps(Producto dominio);
}
