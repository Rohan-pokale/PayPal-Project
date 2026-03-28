package com.paypal.user_service.Services;

import com.paypal.user_service.Entity.Users;

import java.util.List;

public interface UserService {

    Users createUser(Users users);

    Users getUserById(Long id);

    List<Users> getAllUsers();
}
