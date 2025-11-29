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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final PublisherRepository publisherRepository;

    public BookDto create(AddBookRequest request) {

        Book book = new Book();

        book.setTitle( request.getTitle() );
        book.setDescription( request.getDescription() );
        book.setIsbn( request.getIsbn() );
        book.setPublishedDate( request.getPublishedDate() );
        book.setAvailable(request.getAvailable());

        Publisher publisher = publisherRepository.findById(request.getPublisherId())
                .orElseThrow(() -> new NotFoundException("Publisher not found"));
        book.setPublisher( publisher );

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category not found"));
        book.setCategory( category );

        List<Author> authors = authorRepository.findAllById(request.getAuthorIds());
        if (authors.isEmpty()) throw new IllegalArgumentException("At least one author must be provided");
        book.setAuthors(authors);

        Book newBook = bookRepository.save(book);

        return new BookDto( newBook );
    }

    public BookDto getBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found"));

        return new BookDto( book );
    }

    public List<BookDto> getBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(BookDto::new)
                .toList();
    }
}
