package com.bookshop.batighor.repository;

import com.bookshop.batighor.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
