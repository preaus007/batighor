package com.bookshop.batighor.entity;

import com.bookshop.batighor.utils.audit.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Getter
@Setter
@Entity
@Table( name = "books" )
public class Book extends AuditableEntity {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;

    @NotBlank( message = "Title is required" )
    @Size( min = 2, max = 255, message = "Title must be 2–255 characters" )
    private String title;

    @Size( max = 1000, message = "Description cannot exceed 1000 characters" )
    private String description;

    @NotBlank( message = "ISBN is required" )
    @Size( min = 10, max = 13, message = "ISBN must be 10–13 characters" )
    private String isbn;

    @PastOrPresent( message = "Published date cannot be in the future" )
    private LocalDate publishedDate;

    private String bookImageUrl;

    @PositiveOrZero( message = "Negative price is not acceptable" )
    private BigDecimal price;

    @PositiveOrZero( message = "Negative not acceptable" )
    private Integer quantity;

    private Integer totalSold;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id", nullable = false)
    @NotNull(message = "Publisher is required")
    private Publisher publisher;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    @NotNull(message = "Category is required")
    private Category category;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors = new ArrayList<>();
}
