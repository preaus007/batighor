package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.Author;
import com.bookshop.batighor.entity.Book;
import com.bookshop.batighor.entity.Category;
import com.bookshop.batighor.entity.Publisher;
import com.bookshop.batighor.repository.AuthorRepository;
import com.bookshop.batighor.repository.BookRepository;
import com.bookshop.batighor.repository.CategoryRepository;
import com.bookshop.batighor.repository.PublisherRepository;
import com.bookshop.batighor.request.AddBookRequest;
import com.bookshop.batighor.response.BookDto;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import com.bookshop.batighor.utils.responses.BasicResponse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final PublisherRepository publisherRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public BookDto create(AddBookRequest request) {
        Publisher publisher = publisherRepository.findById( request.getPublisherId() )
                .orElseThrow( () -> new NotFoundException( "Publisher not found" ) );

        Category category = categoryRepository.findById( request.getCategoryId() )
                .orElseThrow( () -> new NotFoundException( "Category not found" ) );

        List<Author> authors = authorRepository.findAllById( request.getAuthorIds() );
        if (authors.isEmpty()) throw new IllegalArgumentException( "At least one author must be provided" );

        Book book = new Book();
        book.setTitle( request.getTitle() );
        book.setDescription( request.getDescription() );
        book.setIsbn( request.getIsbn() );
        book.setPublishedDate( request.getPublishedDate() );
        book.setAvailable( request.getAvailable() );
        book.setPublisher( publisher );
        book.setCategory( category );
        book.setAuthors( authors );

        Book savedBook = bookRepository.save( book );

        List<BasicResponse> authorResponses = authors.stream()
                .map( a -> new BasicResponse( a.getId(), a.getName() ) )
                .collect( Collectors.toList() );

        String formattedDate = savedBook.getPublishedDate() != null
                ? savedBook.getPublishedDate().format( DateTimeFormatter.ofPattern( "d MMM, yyyy" ) )
                : null;

        return new BookDto(
                savedBook.getId(),
                savedBook.getTitle(),
                savedBook.getDescription(),
                savedBook.getIsbn(),
                formattedDate,
                savedBook.getAvailable(),
                publisher.getName(),
                category.getName(),
                authorResponses
        );
    }

    public BookDto getBook(Long id) {
        Book book = bookRepository.findByIdWithRelations(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        return getBookDto(book);
    }

    public List<BookDto> getBooks() {
        List<Book> books = bookRepository.findAllWithRelations();

        return books.stream().map(this::getBookDto).toList();
    }

    private BookDto getBookDto( Book book ) {
        List<BasicResponse> authors = book.getAuthors().stream()
                .map( a -> new BasicResponse( a.getId(), a.getName() ) )
                .collect( Collectors.toList() );

        String publishedDate = book.getPublishedDate() != null
                ? book.getPublishedDate().format( DateTimeFormatter.ofPattern( "d MMM, yyyy" ) )
                : null;

        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getIsbn(),
                publishedDate,
                book.getAvailable(),
                book.getPublisher().getName(),
                book.getCategory().getName(),
                authors
        );
    }
}
