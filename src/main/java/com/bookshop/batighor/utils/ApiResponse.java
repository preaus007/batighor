package com.bookshop.batighor.utils;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private String message;
    private int status;
    private T data;

    public ApiResponse( String message, int status ) {
        this.message = message;
        this.status = status;
    }

    public ApiResponse( String message, int status, T data ) {
        this(  message, status );
        this.data = data;
    }
}
