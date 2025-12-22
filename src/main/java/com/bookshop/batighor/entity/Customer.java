package com.bookshop.batighor.entity;

import com.bookshop.batighor.utils.audit.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table( name = "customers" )
public class Customer extends AuditableEntity {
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

    private Boolean isRegistered;

    @ManyToOne( fetch = FetchType.LAZY )
    @JoinColumn( name = "address_id" )
    private Address address;
}
