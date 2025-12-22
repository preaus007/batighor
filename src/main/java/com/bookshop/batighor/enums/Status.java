package com.bookshop.batighor.enums;

public enum Status {
    PENDING( "Pending" ),
    DELIVERED( "Delivered" );

    private final String value;

    Status( String value ) {
        this.value = value;
    }
}
