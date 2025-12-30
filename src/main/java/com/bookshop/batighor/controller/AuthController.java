package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.LogInRequest;
import com.bookshop.batighor.response.LogInResponse;
import com.bookshop.batighor.service.AuthService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping( "/auth" )
public class AuthController {

    private final AuthService authService;

    @PostMapping( "/login" )
    public ApiResponse<LogInResponse> login( @Valid @RequestBody LogInRequest request ) {
        LogInResponse response = authService.login( request );
        return new ApiResponse<>(
                "",
                HttpStatus.OK.value(),
                response
        );
    }

}
