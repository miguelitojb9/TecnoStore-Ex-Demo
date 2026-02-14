package com.tecnostore.product_service.domain.model.exception;


/**
 * 🎯 EXCEPCIÓN DE DOMINIO: Errores del negocio
 *
 * Diferencia errores de negocio de errores técnicos
 */
public class DomainException extends  RuntimeException{

    public DomainException(String message) {
        super(message);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
