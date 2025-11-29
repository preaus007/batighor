package com.bookshop.batighor.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AddPublisherRequest {
    private String name;
    private String address;
}
