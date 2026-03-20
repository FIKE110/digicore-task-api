package com.fortune.digicore_task_api.dto;

import com.fortune.digicore_task_api.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStatusRequest {
    
    @NotNull(message = "Status is required. Valid values are: PENDING, COMPLETED")
    private TaskStatus status;
}