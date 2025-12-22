package com.bookshop.batighor.request;

import com.bookshop.batighor.dto.CartItemDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddOrderRequest {
    private String customerName;
    private String email;
    private String phoneNumber;

    private String street;
    private String city;
    private String state;
    private String postalCode;

    private Boolean isRegistered;
    private List<CartItemDto> cartItems;
}
