package com.intern.service;

import com.intern.entity.User;
import com.intern.exception.ResourceNotFoundException;
import com.intern.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setPassword(null); // Always protect the password
        return user;
    }

    // Member 1 can add methods here later like:
    // public User updateProfile(Long id, ProfileDto profileDto) { ... }
}