package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddAuthorRequest;
import com.bookshop.batighor.response.AuthorDto;
import com.bookshop.batighor.service.AuthorService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController( AuthorService authorService ) {
        this.authorService = authorService;
    }

    // CREATE AUTHOR
    @PostMapping
    public ApiResponse<AuthorDto> createAuthor(
            @Valid @RequestBody AddAuthorRequest request ) {

        AuthorDto author = authorService.create( request );
        return new ApiResponse<>(
                "New author created",
                HttpStatus.CREATED.value(),
                author
        );
    }

    // GET AUTHOR BY ID
    @GetMapping( "/{id}" )
    public ApiResponse<AuthorDto> getAuthor(
            @PathVariable Long id ) {
        AuthorDto author = authorService.getAuthor( id );
        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                author
        );
    }

    // GET ALL
    @GetMapping
    public ApiResponse<List<AuthorDto>> getAuthors( ) {
        List<AuthorDto> authors = authorService.getAuthors();
        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                authors
        );
    }
}
