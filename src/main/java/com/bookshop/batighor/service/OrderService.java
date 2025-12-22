package com.bookshop.batighor.service;

import com.bookshop.batighor.dto.CartItemDto;
import com.bookshop.batighor.entity.*;
import com.bookshop.batighor.enums.Status;
import com.bookshop.batighor.repository.*;
import com.bookshop.batighor.request.AddOrderRequest;
import com.bookshop.batighor.utils.OrderNumberGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor( onConstructor_ = {@Autowired} )
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final BookRepository bookRepository;

    @Transactional
    public Boolean createOrder( AddOrderRequest request ) {

        if( request.getCartItems() == null || request.getCartItems().isEmpty() ) {
            throw new IllegalArgumentException( "Cart cannot be empty" );
        }

        Address address = addCustomerAddress( request );
        Customer customer = addNewCustomer( request, address );

        Order order = new Order();
        order.setCustomer( customer );
        order.setAddress( address );
        order.setOrderNumber( OrderNumberGenerator.generate() );
        order.setStatus( Status.PENDING );
        order.setOrderDate( LocalDateTime.now() );

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItemDto cartItem : request.getCartItems()) {
            Book book = bookRepository.findById(cartItem.getBookId())
                    .orElseThrow(() -> new RuntimeException("Book not found"));

            if (book.getQuantity() < cartItem.getQuantity()) {
                throw new IllegalStateException(
                        "Not enough stock for book: " + book.getTitle()
                );
            }

            book.setQuantity(book.getQuantity() - cartItem.getQuantity());
            book.setTotalSold(
                    book.getTotalSold() == null
                            ? cartItem.getQuantity()
                            : book.getTotalSold() + cartItem.getQuantity()
            );

            bookRepository.save( book );

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(book);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(book.getPrice());

            orderItems.add(orderItem);

            totalAmount = totalAmount.add(
                    book.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()))
            );
        }

        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);
        orderRepository.save( order );

        return true;
    }

    private Address addCustomerAddress( AddOrderRequest request ) {
        Address address = new Address();
        address.setStreet( request.getStreet() );
        address.setCity( request.getCity() );
        address.setState( request.getState() );
        address.setPostalCode( request.getPostalCode() );
        address = addressRepository.save( address );
        return address;
    }

    private Customer addNewCustomer( AddOrderRequest request, Address address ) {
        Customer customer = new Customer();
        customer.setName( request.getCustomerName() );
        customer.setEmail( request.getEmail() );
        customer.setPhoneNumber( request.getPhoneNumber() );
        customer.setIsRegistered( request.getIsRegistered() );
        customer.setAddress( address );
        customer = customerRepository.save( customer );
        return customer;
    }
}
