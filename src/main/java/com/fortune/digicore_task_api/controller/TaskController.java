package com.fortune.digicore_task_api.controller;

import com.fortune.digicore_task_api.dto.CreateTaskRequest;
import com.fortune.digicore_task_api.dto.TaskResponse;
import com.fortune.digicore_task_api.dto.UpdateStatusRequest;
import com.fortune.digicore_task_api.entity.Task;
import com.fortune.digicore_task_api.exception.TaskNotFoundException;
import com.fortune.digicore_task_api.exception.UserNotFoundException;
import com.fortune.digicore_task_api.repository.TaskRepository;
import com.fortune.digicore_task_api.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Task Management", description = "APIs for managing tasks")
@RequiredArgsConstructor
public class TaskController {
    
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    
    @PostMapping
    @Operation(summary = "Create a new task for a user")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        if (!userRepository.existsById(request.getUserId())) {
            throw new UserNotFoundException("User not found with id: " + request.getUserId());
        }
        
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .userId(request.getUserId())
                .build();
        Task savedTask = taskRepository.save(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(toTaskResponse(savedTask));
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "Get all tasks for a user with pagination")
    public ResponseEntity<Page<TaskResponse>> getTasksByUserId(
            @PathVariable Long userId,
            Pageable pageable) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        
        Page<Task> tasks = taskRepository.findByUserId(userId, pageable);
        return ResponseEntity.ok(tasks.map(this::toTaskResponse));
    }
    
    @PutMapping("/{id}/status")
    @Operation(summary = "Update task status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStatusRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
        
        task.setStatus(request.getStatus());
        Task updatedTask = taskRepository.save(task);
        return ResponseEntity.ok(toTaskResponse(updatedTask));
    }
    
    private TaskResponse toTaskResponse(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getUserId()
        );
    }
}