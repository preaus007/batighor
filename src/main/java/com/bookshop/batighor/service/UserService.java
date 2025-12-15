package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.User;
import com.bookshop.batighor.repository.UserRepository;
import com.bookshop.batighor.request.AddUserRequest;
import com.bookshop.batighor.response.UserDto;
import com.bookshop.batighor.utils.PasswordEncoder;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto createUser( AddUserRequest addUserRequest ) {
        User user = new User( );
        user.setName( addUserRequest.getName() );
        user.setEmail( addUserRequest.getEmail() );
        user.setPhoneNumber( addUserRequest.getPhoneNumber() );
        user.setAddress( addUserRequest.getAddress() );
        user.setPassword( PasswordEncoder.encode( addUserRequest.getPassword() ) );
        user.setRole( addUserRequest.getRole() );

        user = userRepository.save( user );

        return new UserDto( user );
    }

    public UserDto getUser( Long id ) {
        User user = userRepository.findById( id )
                .orElseThrow( () -> new NotFoundException("User not found") );

        return new UserDto( user );
    }

    public List<UserDto> getAllUser() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map( UserDto::new )
                .toList();
    }
}
