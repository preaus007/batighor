package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddPublisherRequest;
import com.bookshop.batighor.response.PublisherDto;
import com.bookshop.batighor.service.PublisherService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;
    public PublisherController( PublisherService publisherService ) {
        this.publisherService = publisherService;
    }

    // CREATE PUBLISHER
    @PostMapping
    public ApiResponse<PublisherDto> create(
            @Valid @RequestBody AddPublisherRequest request ) {

        PublisherDto publisher = publisherService.create( request );
        return new ApiResponse<>(
                "New publisher created",
                HttpStatus.CREATED.value(),
                publisher
        );
    }

    @GetMapping( "/{id}" )
    public ApiResponse<PublisherDto> getPublisher(
            @PathVariable Long id ) {

        PublisherDto publisher = publisherService.getPublisher( id );

        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                publisher
        );
    }

    @GetMapping
    public ApiResponse<List<PublisherDto>> getPublishers() {

        List<PublisherDto> publishers = publisherService.getPublishers();

        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                publishers
        );
    }

}
