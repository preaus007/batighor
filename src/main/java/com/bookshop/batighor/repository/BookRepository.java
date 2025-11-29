package com.bookshop.batighor.repository;

import com.bookshop.batighor.entity.Book;
import com.bookshop.batighor.response.BookDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
