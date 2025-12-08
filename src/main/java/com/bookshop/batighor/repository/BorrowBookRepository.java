package com.bookshop.batighor.repository;

import com.bookshop.batighor.entity.BorrowBook;
import com.bookshop.batighor.response.BorrowBookDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowBookRepository extends JpaRepository<BorrowBook, Long> {

    @Query("""
        SELECT new com.bookshop.batighor.response.BorrowBookDto(
            b.id,
            b.borrowDate,
            b.returnDate,
            b.borrowStatus,
            CONCAT(u.firstName, ' ', u.lastName),
            bk.title
        )
        FROM BorrowBook b
        JOIN b.user u
        JOIN b.book bk
    """)
    List<BorrowBookDto> findAllWithUserNameAndBookTitle();
}
