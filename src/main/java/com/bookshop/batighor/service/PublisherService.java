package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.Publisher;
import com.bookshop.batighor.repository.PublisherRepository;
import com.bookshop.batighor.request.AddPublisherRequest;
import com.bookshop.batighor.response.PublisherDto;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherService {
    private final PublisherRepository publisherRepository;

    public PublisherDto create( AddPublisherRequest addPublisherRequest ) {
        Publisher publisher = new Publisher();

        publisher.setName( addPublisherRequest.getName() );
        publisher.setAddress( addPublisherRequest.getAddress() );

        Publisher newPublisher = publisherRepository.save( publisher );

        return new PublisherDto( newPublisher );
    }

    public PublisherDto getPublisher( Long id ) {
        Publisher publisher = publisherRepository.findById( id )
                .orElseThrow( () -> new NotFoundException( "Publisher not found" ) );

        return new PublisherDto( publisher );
    }

    public List<PublisherDto> getPublishers() {
        List<Publisher> publishers = publisherRepository.findAll();

        return publishers.stream().map( PublisherDto::new ).toList();
    }
}
