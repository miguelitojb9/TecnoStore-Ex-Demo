package com.tecnostore.product_service.domain.model;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * 🎯 ENTIDAD DE DOMINIO: Representa un producto en el negocio
 *
 * CARACTERÍSTICAS CLAVE:
 * - 100% pura (sin anotaciones de frameworks)
 * - Encapsula reglas de negocio
 * - Inmutable por diseño (solo setters controlados)
 */
@Getter
@ToString
public class Producto {


    //Atributos inmutables
    private final String  id;           //identificador unico
    private final Instant createdAt;     //fecha de creacion

    //Atributos mutables (cambian con reglas del negocio)
    private String nombre;                //nombre del producto
    private String description;         //descripcion del producto
    private BigDecimal precio;               //precio del producto
    private Integer stock;                 //cantidad disponible
    private Instant updatedAt;


    /**
     * Constructor para RECONSTRUIR productos desde la BD
     * No aplica validaciones (asumimos que ya eran válidos)
     * Para RECONSTRUIR desde BD (usado por Jackson y MapStruct)
     *      *
     *      * @JsonCreator: Le dice a Jackson que use ESTE constructor
     *      * @JsonProperty: Mapea cada parámetro con el campo JSON correspondiente
     */
    @Builder
    @JsonCreator
    public Producto(
            @JsonProperty("id") String id,
            @JsonProperty("nombre") String nombre,
            @JsonProperty("precio") BigDecimal precio,
            @JsonProperty("stock") Integer stock,
            @JsonProperty("createdAt") Instant createdAt,
            @JsonProperty("updatedAt") Instant updatedAt) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /**
     * Constructor para NUEVOS productos (desde la aplicación)
     * Aplica reglas de negocio en la creación
     */
    public Producto(String nombre, BigDecimal precio, Integer stockIni){
        this.id = UUID.randomUUID().toString(); //Genera un ID único
        this.nombre = nombre;
        this.precio = precio;
        this.stock = (stockIni != null && stockIni >= 0) ? stockIni : 0;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;

        // Validaciones de negocio
        validarPrecioPositivo();
        validarNombre();
    }



    // ===========================================
    // REGLAS DE NEGOCIO (métodos de comportamiento)
    // ===========================================

    /**
     * 📋 REGLA: Reducir stock cuando se vende un producto
     * @param cant Cantidad a reducir (debe ser positiva)
     * @throws IllegalArgumentException si cantidad <= 0
     * @throws IllegalStateException si no hay stock suficiente
     **/
    public void reduceStock(int cant){
        if (cant <= 0) {
            throw new IllegalArgumentException("La cantidad a reducir debe ser positiva");
        }
        if (this.stock < cant) {
            throw new IllegalStateException("No hay stock suficiente para reducir");
        }
        this.stock -= cant;
        this.updatedAt = Instant.now();
    }

    /**
     * 📋 REGLA: Reponer stock cuando llega mercancía
     */
    public  void reponerStock(int cant){
        if (cant <= 0) {
            throw new IllegalArgumentException("La cantidad a reponer debe ser positiva");
        }
        this.stock += cant;
        this.updatedAt = Instant.now();
    }

    /**
     * 📋 REGLA: Actualizar precio (debe ser positivo)
     */
    public void updatePrice(BigDecimal nuevoPrecio){
        if (nuevoPrecio == null || nuevoPrecio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser positivo");
        }
        this.precio = nuevoPrecio;
        this.updatedAt = Instant.now();
    }

    /**
     * 📋 REGLA: Actualizar nombre (no vacío)
     */
    public void updateName(String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (nuevoNombre.length() < 3) {
            throw new IllegalArgumentException("El nombre debe tener al menos 3 caracteres");
        }
        this.nombre = nuevoNombre;
        this.updatedAt = Instant.now();
    }

    /**
     * 📋 REGLA: Verificar disponibilidad
     */
    public boolean isDisponible(int cantidadRequerida) {
        return this.stock >= cantidadRequerida;
    }



    // ===========================================
    // MÉTODOS PRIVADOS DE VALIDACIÓN
    // ===========================================

    private void validarPrecioPositivo() {
        if (precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser positivo");
        }
    }

    private void validarNombre() {
        if (nombre.length() < 3) {
            throw new IllegalArgumentException(
                    "El nombre debe tener al menos 3 caracteres"
            );
        }
    }


}
