package com.bookshop.batighor.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddAuthorRequest {
    @NotBlank(message = "Author name is required")
    @Size(min = 2, max = 255)
    private String name;

    @Size(max = 1000)
    private String biography;

    @Past(message = "Birthdate must be a past date")
    private LocalDate dateOfBirth;
}
