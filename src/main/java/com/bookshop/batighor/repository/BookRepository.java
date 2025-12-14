package com.bookshop.batighor.repository;

import com.bookshop.batighor.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    @Query( """
        SELECT b FROM Book b
        LEFT JOIN FETCH b.publisher
        LEFT JOIN FETCH b.category
        LEFT JOIN FETCH b.authors
        WHERE b.id = :id
        AND b.isDeleted = false
    """ )
    Optional<Book> findByIdWithRelations( Long id );

    @Query( """
        SELECT DISTINCT b FROM Book b
        LEFT JOIN FETCH b.publisher
        LEFT JOIN FETCH b.category
        LEFT JOIN FETCH b.authors
        WHERE b.isDeleted = false
    """ )
    List<Book> findAllWithRelations();
}
