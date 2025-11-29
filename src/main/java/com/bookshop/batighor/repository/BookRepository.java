package com.bookshop.batighor.repository;

import com.bookshop.batighor.entity.Book;
import com.bookshop.batighor.response.BookDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
    SELECT 
        b.id AS id,
        b.title AS title,
        b.description AS description,
        b.isbn AS isbn,
        b.publishedDate AS publishedDate,
        b.available AS available,
        p.name AS publisherName,
        c.name AS categoryName
    FROM Book b
    JOIN b.publisher p
    JOIN b.category c
""")
    List<BookDto> findAllProjectedBooks();
}
