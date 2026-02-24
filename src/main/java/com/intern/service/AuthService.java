package com.intern.service;

import com.intern.dto.LoginRequest;
import com.intern.dto.RegisterRequest;
import com.intern.entity.User;
import com.intern.exception.InvalidCredentialsException;
import com.intern.exception.UserAlreadyExistsException;
import com.intern.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("User not found with email: " + request.getEmail()));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        user.setPassword(null); // Clear password before returning
        return user;
    }

    public User register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("Email is already registered: " + request.getEmail());
        }

        User newUser = new User();
        newUser.setName(request.getName());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(request.getPassword());
        newUser.setRole(request.getRole().toUpperCase());

        User savedUser = userRepository.save(newUser);
        savedUser.setPassword(null); // Clear password before returning
        return savedUser;
    }
}