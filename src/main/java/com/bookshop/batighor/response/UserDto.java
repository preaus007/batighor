package com.bookshop.batighor.response;

import com.bookshop.batighor.entity.User;
import com.bookshop.batighor.utils.responses.EnumResponse;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private EnumResponse role;

    public UserDto( User user ) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.phoneNumber = user.getPhoneNumber();
        this.address = user.getAddress();
        this.role = user.getRole() != null ?
                new EnumResponse( user.getRole().name(), user.getRole().getValue() ) : null;
    }
}
