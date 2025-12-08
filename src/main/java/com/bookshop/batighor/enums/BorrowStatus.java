package com.bookshop.batighor.enums;

public enum BorrowStatus {
    BORROWED( "borrowed" ),
    RETURNED( "returned" ),
    LATE( "late" );

    private String value;

    BorrowStatus( String value ) { this.value = value; }
}