package com.bookshop.batighor.request;

import com.bookshop.batighor.enums.BorrowStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AddBorrowBookRequest {

    @NotNull(message = "Borrow date is required")
    private LocalDateTime borrowDate;

    @NotNull(message = "Return date is required")
    private LocalDateTime returnDate;

    @NotNull(message = "Borrow status is required")
    private BorrowStatus borrowStatus;

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Book ID is required")
    private Long bookId;
}