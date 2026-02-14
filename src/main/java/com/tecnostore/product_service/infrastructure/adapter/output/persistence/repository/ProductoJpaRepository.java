package com.tecnostore.product_service.infrastructure.adapter.output.persistence.repository;

import com.tecnostore.product_service.infrastructure.adapter.output.persistence.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;


/**
 * 🎯 REPOSITORIO SPRING DATA: Implementación técnica de JPA
 *
 * Spring Data genera automáticamente la implementación
 * Sabe de JPA, de SQL, de bases de datos
 */
@Repository
public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, String> {
    // Derivado del nombre del método → Spring Data genera la consulta
    List<ProductoEntity> findByNombreContainingIgnoreCase(String termino);

    // Query personalizada con JPQL
    @Query("SELECT p FROM ProductoEntity p WHERE p.precio BETWEEN :min AND :max")
    List<ProductoEntity> findByPrecioInRange(@Param("min") BigDecimal min,
                                             @Param("max") BigDecimal max);

    // Query nativa SQL (si es necesario)
    @Query(value = "SELECT * FROM productos WHERE stock < :umbral",
            nativeQuery = true)
    List<ProductoEntity> findProductosStockBajo(@Param("umbral") Integer umbral);
}
