package com.bookshop.batighor.controller;

import com.bookshop.batighor.entity.Book;
import com.bookshop.batighor.repository.BookRepository;
import com.bookshop.batighor.request.AddBookRequest;
import com.bookshop.batighor.response.BookDto;
import com.bookshop.batighor.service.BookService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {
    private BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ApiResponse<BookDto> createBook(
            @Valid @RequestBody AddBookRequest request) {
        BookDto book = bookService.create(request);
        return new ApiResponse<>(
                "A new book stored",
                HttpStatus.CREATED.value(),
                book
        );
    }
}
