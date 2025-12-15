package com.bookshop.batighor.request;

import com.bookshop.batighor.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddUserRequest {

    @NotBlank( message = "Name is required" )
    @Size( min = 2, max = 255, message = "Name must be 2–255 characters" )
    private String name;

    @NotBlank( message = "Email cannot be empty" )
    @Email( message = "Email must be valid" )
    @Size( max = 150 )
    @Column( nullable = false )
    private String email;

    @NotBlank( message = "Phone number is required" )
    @Size( min = 11, max = 11, message = "Invalid Phone Number" )
    @Column( nullable = false )
    private String phoneNumber;

    @Size( max = 500 )
    private String address;

    @NotBlank( message = "Password cannot be empty" )
    @Size( min = 6, message = "Password must be at least 6 characters" )
    private String password;

    private Role role;

}