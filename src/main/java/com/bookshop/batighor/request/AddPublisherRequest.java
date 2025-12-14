package com.bookshop.batighor.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AddPublisherRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 255, message = "Name must be 2–255 characters")
    private String name;
    private String address;
}
