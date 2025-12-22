package com.bookshop.batighor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table( name = "addresses" )
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( name = "street", nullable = false, length = 500 )
    private String street;

    @Column( nullable = false, length = 100 )
    private String city;

    private String state;

    @Column( name = "postal_code", length = 20 )
    private String postalCode;
}
