package com.bookshop.batighor.response;

import com.bookshop.batighor.utils.DateUtil.DateUtil;
import com.bookshop.batighor.utils.responses.BasicResponse;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
public class BookDto {
    private Long id;
    private String title;
    private String description;
    private String isbn;
    private String publishedDate;
    private String bookImageUrl;
    private BigDecimal price;
    private Integer quantity;
    private BasicResponse publisherName;
    private BasicResponse categoryName;
    private List<BasicResponse> authors;

    public BookDto(Long id, String title, String description,
                   String isbn, LocalDate publishedDate, String bookImageUrl, BigDecimal price, Integer quantity,
                   BasicResponse publisherName, BasicResponse categoryName, List<BasicResponse> authors ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isbn = isbn;
        this.publishedDate = publishedDate != null
                ? DateUtil.dateTimeFormatter( publishedDate )
                : null;
        this.bookImageUrl = bookImageUrl;
        this.price = price;
        this.quantity = quantity;
        this.publisherName = publisherName;
        this.categoryName = categoryName;
        this.authors = authors;
    }
}
