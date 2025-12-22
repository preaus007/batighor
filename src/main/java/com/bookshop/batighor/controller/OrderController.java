package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddOrderRequest;
import com.bookshop.batighor.service.OrderService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping( "/orders" )
@RequiredArgsConstructor( onConstructor_ = {@Autowired} )
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ApiResponse<Boolean> addOrder( @Valid @RequestBody AddOrderRequest addOrderRequest ) {
        Boolean response = orderService.createOrder( addOrderRequest );
        return new ApiResponse<>(
                "Success",
                HttpStatus.CREATED.value(),
                response
        );
    }
}
