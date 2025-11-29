package com.bookshop.batighor.controller;

import com.bookshop.batighor.request.AddCategoryRequest;
import com.bookshop.batighor.response.CategoryDto;
import com.bookshop.batighor.service.CategoryService;
import com.bookshop.batighor.utils.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController( CategoryService categoryService ) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ApiResponse<CategoryDto> create(
            @Valid @RequestBody AddCategoryRequest request) {
        CategoryDto category = categoryService.create(request);
        return new ApiResponse<>(
                "New category created",
                HttpStatus.CREATED.value(),
                category
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<CategoryDto> getCategory(@PathVariable Long id) {
        CategoryDto category = categoryService.getCategory(id);
        return new ApiResponse<>(
                "Category found",
                HttpStatus.OK.value(),
                category
        );
    }

    @GetMapping
    public ApiResponse<List<CategoryDto>> getCategories() {
        List<CategoryDto> categories = categoryService.getCategories();
        return new ApiResponse<>(
                "Success",
                HttpStatus.OK.value(),
                categories
        );
    }
}
