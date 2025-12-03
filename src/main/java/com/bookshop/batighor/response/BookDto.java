package com.bookshop.batighor.response;

import com.bookshop.batighor.utils.responses.BasicResponse;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private Boolean available;
    private String publisherName;
    private String categoryName;
    private List<BasicResponse> authors;

    public BookDto( Long id, String title, String description, String isbn, String publishedDate,
                   Boolean available, String publisherName, String categoryName, List<BasicResponse> authors ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isbn = isbn;
        this.publishedDate = publishedDate;
        this.available = available;
        this.publisherName = publisherName;
        this.categoryName = categoryName;
        this.authors = authors;
    }
}
