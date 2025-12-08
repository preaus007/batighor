package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddBorrowBookRequest;
import com.bookshop.batighor.response.BorrowBookDto;
import com.bookshop.batighor.service.BorrowBookService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/borrow-book")
public class BorrowBookController {
    private final BorrowBookService borrowBookService;

    @PostMapping
    public ApiResponse<BorrowBookDto> createBorrow(@Valid @RequestBody AddBorrowBookRequest request) {
        BorrowBookDto borrowDto = borrowBookService.createBorrowBook(request);
        return new ApiResponse<>("Borrow record created", HttpStatus.CREATED.value(), borrowDto);
    }

    @GetMapping
    public ApiResponse<List<BorrowBookDto>> getAllBorrows() {
        List<BorrowBookDto> borrows = borrowBookService.getAllBorrows();
        return new ApiResponse<>("All borrow records", HttpStatus.OK.value(), borrows);
    }
}
