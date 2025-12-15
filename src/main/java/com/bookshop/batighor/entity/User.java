package com.bookshop.batighor.entity;

import com.bookshop.batighor.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint( columnNames = "email" ),
                @UniqueConstraint( columnNames = "phoneNumber" )
        }
)
public class User {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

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

    @Column( name = "refresh_token" )
    private String refreshToken;

    @Enumerated( EnumType.STRING )
    @Column( name = "role", nullable = false )
    private Role role = Role.USER;
}
