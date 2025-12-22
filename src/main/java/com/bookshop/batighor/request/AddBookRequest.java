package com.bookshop.batighor.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBookRequest {
    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 255, message = "Title must be 2–255 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @NotBlank(message = "ISBN is required")
    @Size(min = 10, max = 13, message = "ISBN must be 10–13 characters")
    private String isbn;

    @PastOrPresent(message = "Published date cannot be in the future")
    private LocalDate publishedDate;

    private String bookImageUrl;

    @PositiveOrZero(message = "Negative price is not acceptable")
    private BigDecimal price;

    @PositiveOrZero(message = "Negative not acceptable")
    private Integer quantity;

    @NotNull(message = "Publisher is required")
    private Long publisherId;

    @NotNull(message = "Category is required")
    private Long categoryId;

    @NotEmpty(message = "At least one author is required")
    private List<Long> authorIds;
}
