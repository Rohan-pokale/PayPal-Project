package com.paypal.user_service.Security;

import com.paypal.user_service.Dto.LoginReqDto;
import com.paypal.user_service.Dto.LoginResDto;
import com.paypal.user_service.Dto.SignUpReqDto;
import com.paypal.user_service.Dto.SignUpResDto;
import com.paypal.user_service.Entity.Role;
import com.paypal.user_service.Entity.Users;
import com.paypal.user_service.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.processing.Find;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public SignUpResDto signUp(SignUpReqDto signUpReqDto) {

        Users user = userRepository.findByEmail(signUpReqDto.getEmail()).orElse(null);

        if (user != null) {
            throw new RuntimeException("User already registered with email: "
                    + signUpReqDto.getEmail());
        }

        Users newUser = modelMapper.map(signUpReqDto, Users.class);
        newUser.setRole(Role.USER);
        newUser.setPassword(passwordEncoder.encode(signUpReqDto.getPassword()));
        newUser = userRepository.save(newUser);

        // ✅ map entity → DTO
        SignUpResDto response = modelMapper.map(newUser, SignUpResDto.class);

        // ✅ set msg manually since Users entity has no msg field
        response.setMsg("Registration successful");

        return response;
    }


    public LoginResDto login(LoginReqDto loginDto) {
        Users user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateAccessToken(user);

        return LoginResDto.builder()
                .token(token)
                .role(user.getRole().name())
                .build();
    }
}
