package com.bookshop.batighor.service;

import com.bookshop.batighor.request.AddAuthorRequest;
import com.bookshop.batighor.entity.Author;
import com.bookshop.batighor.repository.AuthorRepository;
import com.bookshop.batighor.response.AuthorDto;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorDto create( AddAuthorRequest addAuthorRequest ) {
        Author author = new Author();

        author.setName( addAuthorRequest.getName() );
        author.setBiography( addAuthorRequest.getBiography() );
        author.setDateOfBirth( addAuthorRequest.getDateOfBirth() );

        Author newAuthor = authorRepository.save( author );

        return new AuthorDto( newAuthor );
    }

    public AuthorDto getAuthor( Long id ) {
        Author author = authorRepository.findById( id )
                .orElseThrow( () -> new NotFoundException( "Author not found!" ) );

        return new AuthorDto( author );
    }

    public List<AuthorDto> getAuthors( ) {
        List<Author> authors = authorRepository.findAll();
        return authors.stream().map(AuthorDto::new).toList();
    }
}
