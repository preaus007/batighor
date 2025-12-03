package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.User;
import com.bookshop.batighor.repository.UserRepository;
import com.bookshop.batighor.request.AddUserRequest;
import com.bookshop.batighor.response.UserDto;
import com.bookshop.batighor.utils.PasswordEncoder;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto createUser( AddUserRequest addUserRequest ) {
        User user = new User( addUserRequest );
        user.setPassword( PasswordEncoder.encode( addUserRequest.getPassword() ) );

        user = userRepository.save( user );

        return UserDto.builder()
                .id( user.getId() )
                .firstName( user.getFirstName() )
                .lastName( user.getLastName() )
                .email( user.getEmail() )
                .phoneNumber( user.getPhoneNumber() )
                .address( user.getAddress())
                .department( user.getDepartment().getValue() )
                .build();
    }

    public UserDto getUser( Long id ) {
        User user = userRepository.findById( id )
                .orElseThrow( () -> new NotFoundException("User not found") );

        return UserDto.builder()
                .id( user.getId() )
                .firstName( user.getFirstName() )
                .lastName( user.getLastName() )
                .email( user.getEmail() )
                .phoneNumber( user.getPhoneNumber() )
                .address( user.getAddress())
                .department( user.getDepartment().getValue() )
                .build();
    }
}
