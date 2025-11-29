package com.bookshop.batighor.request;

import com.bookshop.batighor.entity.Author;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBookRequest {
    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 255)
    private String title;

    @Size(max = 1000)
    private String description;

    @NotBlank(message = "ISBN is required")
    @Size(min = 10, max = 13)
    private String isbn;

    @PastOrPresent
    private LocalDate publishedDate;

    @NotNull(message = "Availability status is required")
    private Boolean available;

    @NotNull(message = "Author ID is required")
    private List<Long> authorIds;

    @NotNull(message = "Publisher ID is required")
    private Long publisherId;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}
