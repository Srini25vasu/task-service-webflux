package com.platform.task.service.task.dto;

import com.platform.task.service.enums.TaskStatus;
import lombok.Builder;

@Builder
public record TaskDto(
    Long id,
    String name,
    String description,
    String priority,
    TaskStatus status
) {
}
