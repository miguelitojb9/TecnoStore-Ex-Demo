package com.tecnostore.product_service.infrastructure.adapter.output.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * 🎯 ENTIDAD JPA: Representación en base de datos
 *
 * CARACTERÍSTICAS:
 * - Tiene anotaciones JPA (tecnología específica)
 * - No tiene reglas de negocio
 * - Getter/Setter para que Hibernate funcione
 * - Constructores requeridos por JPA
 */
@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor  // Requerido por JPA
@AllArgsConstructor // Para crear entidades completas
public class ProductoEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(nullable = false, length = 200)
    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer stock;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    // Callbacks del ciclo de vida de JPA
    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
        updatedAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Instant.now();
    }
}