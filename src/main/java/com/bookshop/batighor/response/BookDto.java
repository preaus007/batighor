package com.bookshop.batighor.response;

import com.bookshop.batighor.entity.Book;
import com.bookshop.batighor.utils.responses.BasicResponse;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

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
    private List<BasicResponse> author;

    public BookDto( Book book ) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.description = book.getDescription();
        this.isbn = book.getIsbn();
        this.available = book.getAvailable();

        // Format publishedDate safely
        if ( book.getPublishedDate() != null ) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMM, yyyy");
            this.publishedDate = formatter.format(book.getPublishedDate());
        }

        // Fetch publisher and category safely (Lazy)
        this.publisherName = book.getPublisher() != null ? book.getPublisher().getName() : null;
        this.categoryName = book.getCategory() != null ? book.getCategory().getName() : null;

        // Map authors to BasicResponse
        this.author = book.getAuthors() != null
                ? book.getAuthors()
                .stream()
                .map(a -> new BasicResponse(
                        a.getId(),
                        a.getName()
                ))
                .collect(Collectors.toList())
                : null;
    }

}