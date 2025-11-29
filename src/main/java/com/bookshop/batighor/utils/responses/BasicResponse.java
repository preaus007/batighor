package com.bookshop.batighor.utils.responses;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
public class BasicResponse {
    private Long id;
    private String name;

    public BasicResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
