package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddUserRequest;
import com.bookshop.batighor.response.UserDto;
import com.bookshop.batighor.service.UserService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping( "/users" )
public class UserController {
    private final UserService userService;
    public UserController( UserService userService ) {
        this.userService = userService;
    }

    @PostMapping
    public ApiResponse<UserDto> createUser(
            @Valid @RequestBody AddUserRequest addUserRequest) {

        UserDto userDto = userService.createUser( addUserRequest );

        return new ApiResponse<>(
                "User created",
                HttpStatus.CREATED.value(),
                userDto
        );
    }

    @GetMapping
    public ApiResponse<List<UserDto>> getUsers() {
        List<UserDto> response = userService.getAllUser();

        return new ApiResponse<>(
                "Users",
                HttpStatus.OK.value(),
                response
        );
    }

    @GetMapping( "/{id}" )
    public ApiResponse<UserDto> getUserById( @PathVariable( "id" ) long id ) {

        UserDto userDto = userService.getUser( id );

        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                userDto
        );
    }
}
