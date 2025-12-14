package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddBookRequest;
import com.bookshop.batighor.response.BookDto;
import com.bookshop.batighor.service.BookService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ApiResponse<BookDto> createBook( @Valid @RequestBody AddBookRequest request ) {
        BookDto book = bookService.create( request );
        return new ApiResponse<>(
                "A new book stored",
                HttpStatus.CREATED.value(),
                book
        );
    }

    @GetMapping( "/{id}" )
    public ApiResponse<BookDto> getBook( @Valid @PathVariable Long id ) {
        BookDto book = bookService.getBook( id );

        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                book
        );
    }

    @GetMapping
    public ApiResponse<List<BookDto>> getBooks() {
        List<BookDto> books = bookService.getBooks();

        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                books
        );
    }

    @DeleteMapping( "/{id}" )
    public ApiResponse<?> deleteProject( @PathVariable Long id ) {
        String response = bookService.deleteBook( id );

        return ApiResponse.success(
                response + " deleted successfully"
        );
    }

}

