package com.resourcehub.backend.service;

import com.resourcehub.backend.dto.LoginRequest;
import com.resourcehub.backend.dto.RegisterRequest;
import com.resourcehub.backend.entity.User;
import com.resourcehub.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // User Registration
    public User registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email address is already in use!");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword()) // සරලව සූදානම් කිරීමට (පසුව BCrypt PasswordEncoder එකතු කළ හැක)
                .build();

        return userRepository.save(user);
    }

    // User Login
    public User loginUser(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user.getPassword().equals(request.getPassword())) {
                return user; // Success
            }
        }
        throw new RuntimeException("Invalid email or password!");
    }
}