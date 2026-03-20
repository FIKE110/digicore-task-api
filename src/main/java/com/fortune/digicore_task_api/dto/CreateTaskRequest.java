package com.fortune.digicore_task_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateTaskRequest {
    
    @NotBlank(message = "Task title cannot be empty or whitespace")
    private String title;
    
    private String description;
    
    @NotNull(message = "User ID is required to associate the task with a user")
    private Long userId;
}