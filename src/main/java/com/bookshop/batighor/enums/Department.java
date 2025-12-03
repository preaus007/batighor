package com.bookshop.batighor.enums;

import lombok.Getter;

@Getter
public enum Department {
    CSE( "Computer Science and Engineering" ),
    BBA( "Bachelor of Business Administration" ),
    BA( "Bachelor of Arts" );

    private final String value;

    Department( String value ) {
        this.value = value;
    }
}