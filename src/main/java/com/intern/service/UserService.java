package com.intern.service;

import com.intern.dto.UserResponseDTO;
import com.intern.entity.User;
import com.intern.exception.ResourceNotFoundException;
import com.intern.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserResponseDTO getUserById(Long id) {
        // 1. Get the raw database entity
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        //2.Map it to the Safe DTO
        UserResponseDTO response = new UserResponseDTO();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        //Below line is for returning User entity directly it is in previous vertion im updating it now
       // user.setPassword(null); // Always protect the password

        //return the DTO
        return response;
    }

    // Member 1 can add methods here later like:
    // public User updateProfile(Long id, ProfileDto profileDto) { ... }
}