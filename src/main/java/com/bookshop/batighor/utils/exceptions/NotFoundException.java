package com.bookshop.batighor.utils.exceptions;

public class NotFoundException extends RuntimeException{

    public NotFoundException(String message ) {
        super( message );
    }

    public NotFoundException(String entityName, Long entityId ) {
        super( "Request for " + entityName + " with id " + entityId + " not found" );
    }
}
