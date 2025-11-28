package com.bookshop.batighor.response;

import com.bookshop.batighor.entity.Author;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class AuthorDto {
    private Long id;
    private String name;
    private String biography;
    private LocalDate dateOfBirth;

    public AuthorDto( Author author ) {
        this.id = author.getId();
        this.name = author.getName();
        this.biography = author.getBiography();
        this.dateOfBirth = author.getDateOfBirth();
    }
}
