package com.bookshop.batighor.service;

import com.bookshop.batighor.entity.User;
import com.bookshop.batighor.repository.UserRepository;
import com.bookshop.batighor.request.AddUserRequest;
import com.bookshop.batighor.response.UserDto;
import com.bookshop.batighor.utils.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDto createUser( AddUserRequest addUserRequest ) {

        User user = new User( );
        user.setName( addUserRequest.getName() );
        user.setEmail( addUserRequest.getEmail() );
        user.setPhoneNumber( addUserRequest.getPhoneNumber() );
        user.setPassword( passwordEncoder.encode( addUserRequest.getPassword() ) );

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
