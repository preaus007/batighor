package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.Book;
import com.bookshop.batighor.entity.BorrowBook;
import com.bookshop.batighor.entity.User;
import com.bookshop.batighor.repository.BorrowBookRepository;
import com.bookshop.batighor.request.AddBorrowBookRequest;
import com.bookshop.batighor.response.BorrowBookDto;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowBookService {
    private final BorrowBookRepository borrowBookRepository;
    private final EntityManager entityManager;

    public BorrowBookDto createBorrowBook( AddBorrowBookRequest request ) {
        User user = entityManager.getReference(User.class, request.getUserId());
        if( user == null ) throw new NotFoundException("User not found");

        Book book = entityManager.getReference(Book.class, request.getUserId());
        if( book == null ) throw new NotFoundException("Book not found");

        BorrowBook borrow = new BorrowBook();
        borrow.setBorrowDate(request.getBorrowDate());
        borrow.setReturnDate(request.getReturnDate());
        borrow.setBorrowStatus(request.getBorrowStatus());
        borrow.setUser(user);
        borrow.setBook(book);

        BorrowBook savedBorrow = borrowBookRepository.save(borrow);

        return BorrowBookDto.builder()
                .id(savedBorrow.getId())
                .borrowDate(savedBorrow.getBorrowDate())
                .returnDate(savedBorrow.getReturnDate())
                .borrowStatus(savedBorrow.getBorrowStatus())
                .userName(user.getFirstName() + " " + user.getLastName())
                .bookTitle(savedBorrow.getBook().getTitle())
                .build();
    }

    public List<BorrowBookDto> getAllBorrows() {
        List<BorrowBookDto> borrowBooksList = borrowBookRepository.findAllWithUserNameAndBookTitle();
        if(borrowBooksList.isEmpty()) {
            throw new NotFoundException("No borrowed books found");
        }
        return borrowBooksList;
    }
}
