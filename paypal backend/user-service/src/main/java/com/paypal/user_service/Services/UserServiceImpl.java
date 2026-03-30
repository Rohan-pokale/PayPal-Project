package com.paypal.user_service.Services;

import com.paypal.user_service.Dto.UserResponseDto;
import com.paypal.user_service.Entity.Users;
import com.paypal.user_service.Exceptions.ResourceNotFoundException;
import com.paypal.user_service.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;


    @Override
    public UserResponseDto getUserById(Long id) {
        log.info("Fetching user with id: {}", id);

         Users user=userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Users not found with id: " + id));

         return modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Users findByEmail(String email) {
        log.info("Fetching user with email: {}", email);

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Users not found with email: " + email));
    }

}
