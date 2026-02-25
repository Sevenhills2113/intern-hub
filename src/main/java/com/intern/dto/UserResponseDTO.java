package com.intern.dto;

import lombok.Data;

@Data
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String role;

    // Notice: Password is completely missing. It is impossible to leak!
}
