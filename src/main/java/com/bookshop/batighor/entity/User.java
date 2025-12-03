package com.bookshop.batighor.entity;

import com.bookshop.batighor.enums.Department;
import com.bookshop.batighor.request.AddUserRequest;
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
                @UniqueConstraint(columnNames = "email"),
                @UniqueConstraint(columnNames = "phoneNumber")
        }
)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    @Size(max = 100)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100)
    private String lastName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email must be valid")
    @Size(max = 150)
    @Column(nullable = false)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 20)
    @Column(nullable = false)
    private String phoneNumber;

    @NotBlank(message = "Address cannot be empty")
    @Size(max = 255)
    private String address;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Department is required")
    private Department department;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public User( AddUserRequest addUserRequest ) {
        this.firstName = addUserRequest.getFirstName();
        this.lastName = addUserRequest.getLastName();
        this.email = addUserRequest.getEmail();
        this.phoneNumber = addUserRequest.getPhoneNumber();
        this.address = addUserRequest.getAddress();
        this.department = addUserRequest.getDepartment();
    }
}
