package com.tecnostore.product_service.infrastructure.adapter.output.persistence.adapter;


import com.tecnostore.product_service.domain.model.Producto;
import com.tecnostore.product_service.domain.repository.ProductoRepository;
import com.tecnostore.product_service.infrastructure.adapter.output.persistence.entity.ProductoEntity;
import com.tecnostore.product_service.infrastructure.adapter.output.persistence.mapper.ProductoPersistenceMapper;
import com.tecnostore.product_service.infrastructure.adapter.output.persistence.repository.ProductoJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 🎯 ADAPTADOR DE PERSISTENCIA: Implementa el puerto del dominio
 *
 * RESPONSABILIDADES:
 * 1. Implementar la interfaz ProductoRepository (del dominio)
 * 2. Usar tecnología específica (JpaRepository)
 * 3. Convertir entre Dominio y Entidad
 * 4. Aislar al dominio de los detalles técnicos
 */

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductoPersistenceAdapter implements ProductoRepository {

    // Dependencias de infraestructura (tecnología específica)
    private final ProductoJpaRepository jpaRepository;
    private final ProductoPersistenceMapper mapper;

    @Override
    public Producto save(Producto producto) {

        log.debug("Guardando producto: {}", producto.getId());
        //1. Convertir de Dominio a Entidad
        ProductoEntity entity = mapper.toEntity(producto);

        //2. Guardar usando JpaRepository
        ProductoEntity savedEntity = jpaRepository.save(entity);

        //3. Convertir de Entidad a Dominio
        return mapper.toDomain(savedEntity);

    }
    @Override
    public Optional<Producto> findById(String id) {
        log.debug("Buscando producto por id: {}", id);

        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Producto> findAll() {
        log.debug("Listando todos los productos");

        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        log.debug("Eliminando producto: {}", id);
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(String id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public List<Producto> findByNombreContaining(String termino) {
        return jpaRepository.findByNombreContainingIgnoreCase(termino).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> findByPrecioBetween(BigDecimal min, BigDecimal max) {
        return jpaRepository.findByPrecioInRange(min, max).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> findByStockLessThan(Integer stockMinimo) {
        return jpaRepository.findProductosStockBajo(stockMinimo).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}