package com.platform.task.service.task.dto;

import com.platform.task.service.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record TaskDto(
    Long id,
    @NotBlank(message = "Name is required")
    String name,
    String description,
    @NotBlank(message = "Priority is required")
    String priority,
    @NotNull(message = "Status is required")
    TaskStatus status
) {
}
