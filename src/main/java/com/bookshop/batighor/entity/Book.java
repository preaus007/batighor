package com.bookshop.batighor.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Getter
@Setter
@Entity
@Table( name = "books" )
public class Book {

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

    @ManyToOne
    @JoinColumn( name = "author_id", nullable = false )
    @NotNull( message = "Author name is required" )
    private Author author;

    @ManyToOne
    @JoinColumn(name = "publisher_id", nullable = false)
    @NotNull(message = "Publisher is required")
    private Publisher publisher;

    @PastOrPresent(message = "Published date cannot be in the future")
    private LocalDate publishedDate;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    @NotNull(message = "Category is required")
    private Category category;

    @NotNull
    private Boolean available;

}
