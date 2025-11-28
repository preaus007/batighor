package com.bookshop.batighor.repository;

import com.bookshop.batighor.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
