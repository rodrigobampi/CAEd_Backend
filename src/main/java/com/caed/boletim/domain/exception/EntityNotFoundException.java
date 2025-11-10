package com.caed.boletim.domain.exception;

public class EntityNotFoundException extends DomainException {
    private static final long serialVersionUID = 1L;
    
    public EntityNotFoundException(String message) {
        super(message);
    }
    
    public EntityNotFoundException(String entityName, Object id) {
        super(entityName + " não encontrado com ID: " + id);
    }
}
