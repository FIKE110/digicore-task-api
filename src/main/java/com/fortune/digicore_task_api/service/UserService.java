package com.fortune.digicore_task_api.service;

import com.fortune.digicore_task_api.dto.CreateUserRequest;
import com.fortune.digicore_task_api.entity.User;
import com.fortune.digicore_task_api.exception.DuplicateEmailException;
import com.fortune.digicore_task_api.exception.UserNotFoundException;
import com.fortune.digicore_task_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(CreateUserRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateEmailException(request.getEmail());
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }
}