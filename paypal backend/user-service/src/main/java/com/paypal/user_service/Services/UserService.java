package com.paypal.user_service.Services;

import com.paypal.user_service.Dto.UserResponseDto;
import com.paypal.user_service.Entity.Users;

import java.util.List;
import java.util.Optional;

public interface UserService {


    UserResponseDto getUserById(Long id);

    Users findByEmail(String email);

    List<Users> getAllUsers();
}
