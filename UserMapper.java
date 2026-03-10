package com.userapi.mapper;

import com.userapi.dto.UserDTO;
import com.userapi.entity.User;

public class UserMapper {

    public static User mapToEntity(UserDTO dto){
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setCity(dto.getCity());
        return user;
    }
}
