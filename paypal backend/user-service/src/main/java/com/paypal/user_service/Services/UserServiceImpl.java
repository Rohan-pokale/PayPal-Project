package com.paypal.user_service.Services;

import com.paypal.user_service.Entity.Users;
import com.paypal.user_service.Exceptions.ResourceNotFoundException;
import com.paypal.user_service.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public Users createUser(Users users) {
        return userRepository.save(users);
    }

    @Override
    public Users getUserById(Long id) {
        log.info("Fetching user with id: {}", id);

        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Users not found with id: " + id));
    }

    @Override
    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }
}
