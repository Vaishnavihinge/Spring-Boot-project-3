package com.userapi.service;

import com.userapi.entity.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    List<User> getAllUser();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
