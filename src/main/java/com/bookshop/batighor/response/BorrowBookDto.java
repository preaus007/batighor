package com.bookshop.batighor.response;

import com.bookshop.batighor.enums.BorrowStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowBookDto {
    private Long id;
    private LocalDateTime borrowDate;
    private LocalDateTime returnDate;
    private BorrowStatus borrowStatus;
    private String userName;
    private String bookTitle;
}
