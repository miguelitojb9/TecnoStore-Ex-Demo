package com.tecnostore.product_service.domain.repository;


import com.tecnostore.product_service.domain.model.Producto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 🎯 PUERTO DE SALIDA: Define QUÉ necesita el dominio de persistencia
 *
 * - Es una INTERFAZ (contrato)
 * - Vive en el DOMINIO (capa interior)
 * - No sabe cómo se implementa (JPA, MongoDB, archivo)
 * - Define operaciones en lenguaje de dominio (Producto, no Entity)
 */
public interface ProductoRepository {

    // Comandos
    Producto save(Producto producto);
    void deleteById(String id);

    // Consultas
    Optional<Producto> findById(String id);
    List<Producto> findAll();
    boolean existsById(String id);

    // Consultas específicas (opcional)
    List<Producto> findByNombreContaining(String termino);
    List<Producto> findByPrecioBetween(BigDecimal min, BigDecimal max);
    List<Producto> findByStockLessThan(Integer stockMinimo);
}
