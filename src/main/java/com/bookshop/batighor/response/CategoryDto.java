package com.bookshop.batighor.response;

import com.bookshop.batighor.entity.Category;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
public class CategoryDto {
    private Long id;
    private String name;

    public CategoryDto( Category category ) {
        this.id = category.getId();
        this.name = category.getName();
    }
}
