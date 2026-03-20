package com.fortune.digicore_task_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {
    
    @NotBlank(message = "Name cannot be empty or whitespace")
    private String name;
    
    @NotBlank(message = "Email address is required")
    @Email(message = "Please provide a valid email address (e.g., user@example.com)")
    private String email;
}