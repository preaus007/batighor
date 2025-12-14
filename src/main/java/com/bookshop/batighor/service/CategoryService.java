package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.Category;
import com.bookshop.batighor.repository.CategoryRepository;
import com.bookshop.batighor.request.AddCategoryRequest;
import com.bookshop.batighor.response.CategoryDto;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryDto create( AddCategoryRequest request ) {
        Category category = new Category();

        category.setName( request.getName() );

        Category saved = categoryRepository.save( category );

        return new CategoryDto( saved );
    }

    public CategoryDto getCategory( Long id ) {
        Category category = categoryRepository.findById( id )
                .orElseThrow( () -> new NotFoundException( "Category not found" ) );

        return new CategoryDto( category );
    }

    public List<CategoryDto> getCategories() {
        return categoryRepository.findAll()
                .stream()
                .map( CategoryDto::new )
                .toList();
    }

    public CategoryDto updateCategory( Long id, AddCategoryRequest request ) {
        Category category = categoryRepository.findById(id)
                .orElseThrow( () -> new NotFoundException( "Category not found" ) );

        category.setName( request.getName() );
        Category updated = categoryRepository.save( category );

        return new CategoryDto( updated );
    }

    public void deleteCategory( Long id ) {
        if ( !categoryRepository.existsById( id ) ) {
            throw new NotFoundException("Category not found");
        }
        categoryRepository.deleteById(id);
    }

}
