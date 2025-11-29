package com.bookshop.batighor.response;

import com.bookshop.batighor.entity.Publisher;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class PublisherDto {
    private Long id;
    private String name;
    private String address;

    public PublisherDto( Publisher publisher ) {
        this.id = publisher.getId();
        this.name = publisher.getName();
        this.address = publisher.getAddress();
    }
}
